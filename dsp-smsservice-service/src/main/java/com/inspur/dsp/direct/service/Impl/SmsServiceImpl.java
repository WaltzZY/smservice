package com.inspur.dsp.direct.service.Impl;


import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.dao.sms.SmsMapper;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.entity.sms.SmsTemplate;
import com.inspur.dsp.direct.entity.vo.RecipientInfo;
import com.inspur.dsp.direct.entity.vo.Supervision;
import com.inspur.dsp.direct.service.BusinessSystemApiClient;
import com.inspur.dsp.direct.service.SmsSendEventService;
import com.inspur.dsp.direct.service.SmsSendRecordService;
import com.inspur.dsp.direct.service.SmsService;
import com.inspur.dsp.direct.service.SmsTemplateService;
import com.inspur.dsp.direct.util.CTools;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author 17074
 * @description 针对表【sms(用于存储通过一定规则生成的短信内容及接收者信息)】的数据库操作Service实现
 * @createDate 2025-05-22 14:39:19
 */
@Service
public class SmsServiceImpl extends ServiceImpl<SmsMapper, Sms>
        implements SmsService {
    @Resource
    private BusinessSystemApiClient businessSystemApiClient;
    @Resource
    private SmsMapper smsMapper;
    @Resource
    private SmsTemplateService smsTemplateService;
    @Resource
    private SmsSendRecordService smsSendRecordService;
    @Resource
    private SmsSendEventService smsSendEventService;


    @Override
    public void saveSms(SmsRule selectrule, List<SmsSendEvent> smsSendEvents) {

        // 根据规则获取短信模板
        SmsTemplate smsTemplate = smsTemplateService.selectTemplateText(selectrule.getMessageTemplateId());

        Map<SmsSendEvent, List<RecipientInfo>> eventRecipientsMap = new HashMap<>();

        // 第一遍循环：建立事件到接收人的映射关系
        for (SmsSendEvent event : smsSendEvents) {
            List<RecipientInfo> recipients = businessSystemApiClient.getRecipientInfo(event, selectrule);
            if (recipients != null && !recipients.isEmpty()) {
                eventRecipientsMap.put(event, recipients);
            }
        }

        // 第二遍循环：批量处理每个事件的接收人
        for (Map.Entry<SmsSendEvent, List<RecipientInfo>> entry : eventRecipientsMap.entrySet()) {
            SmsSendEvent event = entry.getKey();
            List<RecipientInfo> recipients = entry.getValue();


            // 批量创建短信
            List<Sms> smsList = new ArrayList<>();
            for (RecipientInfo info : recipients) {
                smsList.add(createSms(event, info, smsTemplate, selectrule));
            }

            // 批量插入数据库
            if (!smsList.isEmpty()) {
                for (Sms sms : smsList) {
                    smsMapper.insert(sms); // 添加短信
                }

            }
        }

    }

    @Override
    public List<Sms> getDueSms(Date now) {
        try {
            LambdaQueryWrapper<Sms> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Sms::getIsSent, 0)
                    .isNull(Sms::getIsMerged);
            List<Sms> list = list(wrapper);
            List<Sms> sms1 = new ArrayList<>();
            for (Sms sms : list) {
                if (sms.getSendTime() != null && (sms.getSendTime().before(now) || sms.getSendTime().equals(now))) {
                    sms1.add(sms);
                }
            }
            return sms1;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addSms(SmsRule selectrule, Supervision supervisor) {
        Sms sms = new Sms();
        sms.setSmsId(UUID.randomUUID().toString());
        sms.setRecipientPhoneNumber(supervisor.getUserPhone());
        sms.setRecipientName(supervisor.getUserName());
        SmsTemplate smsTemplate = smsTemplateService.selectTemplateText(selectrule.getMessageTemplateId());
        sms.setSmsContent(smsTemplate.getTemplateText());
        sms.setCreationTime(new Date());
        sms.setAssociatedBusinessIdentifier(supervisor.getAssociatedBusinessIdentifier());
        sms.setIsSent(0);
        sms.setBusinessCode(supervisor.getBusinessCode());
        sms.setIsMerged(0);
        sms.setSendTime(new Date());
        sms.setReminderCategory(supervisor.getReminderCategory());
        sms.setProcessIdentifier(selectrule.getProcessIdentifier());
        sms.setStep(selectrule.getStep());
        sms.setOperation(selectrule.getOperation());
    }

    @Override
    @Transactional
    public void merge(SmsRule selectrule) {
        // 1. 查询符合条件的未发送、未合并短信
        LambdaQueryWrapper<Sms> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Sms::getBusinessCode, selectrule.getBusinessCode())
                .eq(Sms::getOperation, selectrule.getOperation())
                .eq(Sms::getProcessIdentifier, selectrule.getProcessIdentifier())
                .eq(Sms::getStep, selectrule.getStep())
                .eq(Sms::getIsSent, 0);
        List<Sms> smsList = list(wrapper);

        // 2. 按手机号、提醒类别和短信内容分组（根据业务需求调整分组条件）
        Map<String, Map<String, List<Sms>>> groupedSms = smsList.stream()
                .collect(Collectors.groupingBy(
                        Sms::getRecipientPhoneNumber,
                        Collectors.groupingBy(sms ->
                                sms.getReminderCategory() + "|" + sms.getSmsContent()
                        )
                ));

        // 3. 处理每组短信
        for (Map.Entry<String, Map<String, List<Sms>>> phoneEntry : groupedSms.entrySet()) {
            String phoneNumber = phoneEntry.getKey();

            for (Map.Entry<String, List<Sms>> contentEntry : phoneEntry.getValue().entrySet()) {
                List<Sms> sameSmsList = contentEntry.getValue();


                // 4. 标记原记录为已合并
                sameSmsList.forEach(sms -> {
                    sms.setIsMerged(1);
                    updateById(sms);
                });

                // 5. 创建合并后的新记录
                Sms mergedSms = new Sms();
                // 使用第一条记录作为基础
                Sms firstSms = sameSmsList.get(0);

                // 设置基本信息
                mergedSms.setSmsId(UUID.randomUUID().toString());
                mergedSms.setRecipientPhoneNumber(phoneNumber);
                mergedSms.setRecipientName(firstSms.getRecipientName());
                mergedSms.setCreationTime(new Date());
                mergedSms.setAssociatedBusinessIdentifier(firstSms.getAssociatedBusinessIdentifier());
                mergedSms.setBusinessCode(firstSms.getBusinessCode());
                mergedSms.setSendTime(firstSms.getSendTime()); // 或根据业务规则调整
                mergedSms.setReminderCategory(firstSms.getReminderCategory());
                mergedSms.setProcessIdentifier(firstSms.getProcessIdentifier());
                mergedSms.setStep(firstSms.getStep());
                mergedSms.setOperation(firstSms.getOperation());
                mergedSms.setIsSent(0);
                mergedSms.setSmsContent(firstSms.getSmsContent());
                save(mergedSms);
            }
        }
    }

    @Override
    @Transactional
    public void merge2(SmsRule selectrule) {
        // 1. 查询符合条件的未发送、未合并短信
        LambdaQueryWrapper<Sms> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Sms::getBusinessCode, selectrule.getBusinessCode())
                .eq(Sms::getIsSent, 0);
        List<Sms> smsList = list(wrapper);

        // 2. 按手机号、提醒类别和短信内容分组（根据业务需求调整分组条件）
        Map<String, Map<String, List<Sms>>> groupedSms = smsList.stream()
                .collect(Collectors.groupingBy(
                        Sms::getRecipientPhoneNumber,
                        Collectors.groupingBy(sms ->
                                sms.getReminderCategory() + "|" + sms.getSmsContent()
                        )
                ));

        // 3. 处理每组短信
        for (Map.Entry<String, Map<String, List<Sms>>> phoneEntry : groupedSms.entrySet()) {
            String phoneNumber = phoneEntry.getKey();

            for (Map.Entry<String, List<Sms>> contentEntry : phoneEntry.getValue().entrySet()) {
                List<Sms> sameSmsList = contentEntry.getValue();

                // 4. 标记原记录为已合并
                sameSmsList.forEach(sms -> {
                    sms.setIsMerged(1);
                    updateById(sms);
                });

                // 5. 创建合并后的新记录
                Sms mergedSms = new Sms();
                // 使用第一条记录作为基础
                Sms firstSms = sameSmsList.get(0);

                // 设置基本信息
                mergedSms.setSmsId(UUID.randomUUID().toString());
                mergedSms.setRecipientPhoneNumber(phoneNumber);
                mergedSms.setRecipientName(firstSms.getRecipientName());
                mergedSms.setCreationTime(new Date());
                mergedSms.setAssociatedBusinessIdentifier(firstSms.getAssociatedBusinessIdentifier());
                mergedSms.setBusinessCode(firstSms.getBusinessCode());
                mergedSms.setSendTime(firstSms.getSendTime()); // 或根据业务规则调整
                mergedSms.setReminderCategory(firstSms.getReminderCategory());
                mergedSms.setProcessIdentifier(firstSms.getProcessIdentifier());
                mergedSms.setStep(firstSms.getStep());
                mergedSms.setOperation(firstSms.getOperation());
                mergedSms.setIsSent(0);
                mergedSms.setSmsContent(firstSms.getSmsContent());
                save(mergedSms);
            }
        }
    }


    @Override
    @Transactional
    public void merge3(SmsRule selectrule) {
        // 1. 查询符合条件的未发送、未合并短信
        LambdaQueryWrapper<Sms> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Sms::getBusinessCode, selectrule.getBusinessCode())
                .eq(Sms::getOperation, selectrule.getOperation())
                .eq(Sms::getIsSent, 0);

// 1. 拆分 selectrule.getProcessIdentifier()，假设用逗号分隔
        String processIdentifiers = selectrule.getProcessIdentifier();
        if (StringUtils.isNotBlank(processIdentifiers)) {
            List<String> identifierList = Arrays.asList(processIdentifiers.split(","));
            // 2. 使用 in 条件查询，只要 Sms.processIdentifier 等于 identifierList 中的任意一个即可
            wrapper.in(Sms::getProcessIdentifier, identifierList);
        }

        List<Sms> smsList = list(wrapper);
        // 2. 按手机号、提醒类别和短信内容分组（根据业务需求调整分组条件）
        Map<String, Map<String, List<Sms>>> groupedSms = smsList.stream()
                .collect(Collectors.groupingBy(
                        Sms::getRecipientPhoneNumber,
                        Collectors.groupingBy(sms ->
                                sms.getReminderCategory() + "|" + sms.getSmsContent()
                        )
                ));

        // 3. 处理每组短信
        for (Map.Entry<String, Map<String, List<Sms>>> phoneEntry : groupedSms.entrySet()) {
            String phoneNumber = phoneEntry.getKey();

            for (Map.Entry<String, List<Sms>> contentEntry : phoneEntry.getValue().entrySet()) {
                List<Sms> sameSmsList = contentEntry.getValue();

                // 4. 标记原记录为已合并
                sameSmsList.forEach(sms -> {
                    sms.setIsMerged(1);
                    updateById(sms);
                });

                // 5. 创建合并后的新记录
                Sms mergedSms = new Sms();
                // 使用第一条记录作为基础
                Sms firstSms = sameSmsList.get(0);

                // 设置基本信息
                mergedSms.setSmsId(UUID.randomUUID().toString());
                mergedSms.setRecipientPhoneNumber(phoneNumber);
                mergedSms.setRecipientName(firstSms.getRecipientName());
                mergedSms.setCreationTime(new Date());
                mergedSms.setAssociatedBusinessIdentifier(firstSms.getAssociatedBusinessIdentifier());
                mergedSms.setBusinessCode(firstSms.getBusinessCode());
                mergedSms.setSendTime(firstSms.getSendTime()); // 或根据业务规则调整
                mergedSms.setReminderCategory(firstSms.getReminderCategory());
                mergedSms.setProcessIdentifier(firstSms.getProcessIdentifier());
                mergedSms.setStep(firstSms.getStep());
                mergedSms.setOperation(firstSms.getOperation());
                mergedSms.setIsSent(0);
                mergedSms.setSmsContent(firstSms.getSmsContent());
                save(mergedSms);
            }
        }
    }

    private Sms createSms(SmsSendEvent event, RecipientInfo info, SmsTemplate smsTemplate, SmsRule selectrule) {
        Sms sms = new Sms();
        sms.setSmsId(UUID.randomUUID().toString());
        String userPhone = info.getUserPhone();
        // 解密手机号
        sms.setRecipientPhoneNumber(CTools.decrypt(userPhone));
        sms.setRecipientName(info.getUserName());
        sms.setSmsContent(smsTemplate.getTemplateText());
        sms.setCreationTime(new Date());
        sms.setAssociatedBusinessIdentifier(event.getBusinessPrimaryKey());
        sms.setIsSent(0);
        sms.setBusinessCode(event.getBusinessCode());
        sms.setIsMerged(0);
        sms.setSendTime(calculateSendTime(selectrule));
        sms.setReminderCategory(event.getReminderCategory());
        sms.setProcessIdentifier(selectrule.getProcessIdentifier());
        sms.setStep(selectrule.getStep());
        sms.setOperation(selectrule.getOperation());
        return sms;
    }

    // 计算发送时间的方法
    private Date calculateSendTime(SmsRule selectrule) {
//                一共两种实时和定时
        if (selectrule.getSendTimeMode().equals("实时")) {
            return new Date();
        } else {
//                定时又分为两种,时间点定时和时间日期
            if (selectrule.getTimingType().equals("时间点定时")) {
                //时间点可能是集合类型
                return calculateNextTimePoint(selectrule.getSpecificTime());
            } else {
                //时间日期可能是集合类型
                return calculateNextTimePoint(selectrule.getSpecificTime());
            }
        }
    }

    private Date calculateNextTimePoint(String specificTime) {
        if (specificTime == null || specificTime.trim().isEmpty()) {
            return null;
        }

        // 解析时间列表（支持JSON或单值）
        List<String> timeList;
        try {
            timeList = JSON.parseArray(specificTime, String.class);
            if (timeList.isEmpty() && !specificTime.startsWith("[")) {
                timeList = Collections.singletonList(specificTime);
            }
        } catch (Exception e) {
            timeList = Collections.singletonList(specificTime);
        }

        if (timeList.isEmpty()) {
            return null;
        }

        SimpleDateFormat timeFmt = new SimpleDateFormat("HH:mm:ss");
        Date now = new Date();

        try {
            String nowStr = timeFmt.format(now);
            Date nowTime = timeFmt.parse(nowStr);
            String closestPastTime = null;
            long minDiff = Long.MAX_VALUE;

            // 查找最近的过去时间点
            for (String time : timeList) {
                Date targetTime = timeFmt.parse(time);
                long diff = nowTime.getTime() - targetTime.getTime(); // 计算当前时间与目标时间的差值
                if (diff >= 0 && diff < minDiff) {  // 仅保留过去的最近时间（包含等于）
                    minDiff = diff;
                    closestPastTime = time;
                }
            }

            // 返回最近的过去时间（不跳到明天）
            return closestPastTime != null ?
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                            .parse(new SimpleDateFormat("yyyy-MM-dd").format(now) + " " + closestPastTime) :
                    null;
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
    }









