package com.inspur.dsp.direct.service.Impl;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.entity.sms.*;
import com.inspur.dsp.direct.entity.vo.RecipientInfo;
import com.inspur.dsp.direct.entity.vo.Supervision;
import com.inspur.dsp.direct.service.*;
import com.inspur.dsp.direct.dao.sms.SmsMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

import static com.inspur.dsp.direct.util.CacheUtils.del;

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
        // 从外部获取参数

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
    public void merge() {
        // 1. 查询所有未发送、未合并的短信，按创建时间降序（最新的在前）
        LambdaQueryWrapper<Sms> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Sms::getIsSent, 0)
                .eq(Sms::getIsMerged, 0)
                .orderByDesc(Sms::getCreationTime); // 确保最新的一条在最前面

        List<Sms> smsList = smsMapper.selectList(queryWrapper);

// 2. 按 recipient_phone_number + reminder_category 分组
        Map<String, List<Sms>> groupedSms = smsList.stream()
                .collect(Collectors.groupingBy(
                        sms -> sms.getRecipientPhoneNumber() + "_" + sms.getReminderCategory()
                ));
// 3. 遍历每个分组，保留第一条（最新的一条），其余的删除
        groupedSms.forEach((key, smsGroup) -> {
            if (smsGroup.size() > 1) {  // 如果有重复的
                // 保留第一条（最新的一条）
                Sms smsToKeep = smsGroup.get(0);
                // 其余的删除
                List<String> idsToDelete = smsGroup.stream()
                        .skip(1)  // 跳过第一条
                        .map(Sms::getSmsId)
                        .collect(Collectors.toList());
                if (!idsToDelete.isEmpty()) {
                    smsMapper.deleteBatchIds(idsToDelete);  // 批量删除
                }
            }
        });
    }

    @Override
    public List<Sms> getDueSms(Date now) {
        try {
            LambdaQueryWrapper<Sms> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Sms::getIsSent, 0);
            wrapper.eq(Sms::getIsMerged, 0);
            List<Sms> list = list(wrapper);
            List<Sms> sms1 = new ArrayList<>();
            for (Sms sms : list) {
                if ( sms.getSendTime().before(now)){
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

    }

    private Sms createSms(SmsSendEvent event, RecipientInfo info, SmsTemplate smsTemplate, SmsRule selectrule) {
        Sms sms = new Sms();
        sms.setSmsId(UUID.randomUUID().toString());
        sms.setRecipientPhoneNumber(info.getUserPhone());
        sms.setRecipientName(info.getUserName());
        sms.setSmsContent(smsTemplate.getTemplateText());
        sms.setCreationTime(new Date());
        sms.setAssociatedBusinessIdentifier(event.getBusinessPrimaryKey());
        sms.setIsSent(0);
        sms.setBusinessCode(event.getBusinessCode());
        sms.setIsMerged(0);
        sms.setSendTime(calculateSendTime(selectrule));
        sms.setReminderCategory(event.getReminderCategory());
        delelteSmsSendEvent(event);
        return sms;
    }

    private void delelteSmsSendEvent(SmsSendEvent event) {
        smsSendEventService.removeById(event.getEventId());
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
        List<String> list = JSON.parseArray(specificTime, String.class);
        Date date = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("HH:mm:ss");
        String nowStr = fmt.format(date);
        // 现在时间
        try {
            Date now = fmt.parse(nowStr);
            String closestTime = null;
            long minDiff = Long.MAX_VALUE;
            for (String time : list) {
                Date target = fmt.parse(time);
                long diff = target.getTime() - now.getTime();
                // 只考虑未来的时间
                if (diff > 0 && diff < minDiff) {
                    minDiff = diff;
                    closestTime = time;
                }
            }
            SimpleDateFormat fullFmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String todayTimeStr = new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + " " + closestTime;
            return fullFmt.parse(todayTimeStr);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }




}





