package com.inspur.dsp.direct.service.Impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.inspur.dsp.direct.common.HttpClient;
import com.inspur.dsp.direct.entity.bo.SmsSdkRequest;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsSendRecord;
import com.inspur.dsp.direct.entity.sms.Task;
import com.inspur.dsp.direct.service.SmsRuleService;
import com.inspur.dsp.direct.service.SmsSendRecordService;
import com.inspur.dsp.direct.service.SmsService;
import com.inspur.dsp.direct.service.TaskService;
import com.inspur.dsp.direct.service.smsSdkService.SmsSdkService;
import gov.zwfw.iam.sms.response.SmsResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;


import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;



/**
 * 短信任务调度器
 * 负责根据预设的时间参数从任务池中调度任务
 */
@Component
public class SmsTaskScheduler {
    private static final Logger logger = LoggerFactory.getLogger(SmsTaskScheduler.class);
    @Resource
    private TaskService taskService;
    @Resource
    private SmsRuleService smsRuleService;
    @Resource
    private SmsService smsService;
    @Resource
    private SmsSendRecordService smsSendRecordService;
    @Resource
    private SmsSdkService smsSdkService;

    private static final Logger log = LoggerFactory.getLogger(SmsTaskScheduler.class);

    //调度任务
    @Scheduled(cron = "0 * * * * ?")
    public void scheduleTasks() {
        try {
            // 获取当前时间
            Date now = new Date();

            // 获取到时间的任务
            List<Task> dueTasks = taskService.getDueTasks(now);
            // 处理每个到期任务
            for (Task task : dueTasks) {
                try {
                    // 通过任务来获取规则
                    smsRuleService.byrule(task);
                } catch (Exception e) {
                    logger.error("处理任务失败: {}", task.getTaskId(), e);
                }
            }
        } catch (Exception e) {
            logger.error("任务调度执行失败", e);
        }
    }

    //调度短信
    @Transactional(rollbackFor = Exception.class)
    public void executeSmsSchedule() {
        try {
            // 1. 获取待发送短信列表
            List<Sms> smsToSend = scheduleSms();
            log.info("开始处理{}条待发送短信", smsToSend.size());

            // 2. 发送短信并处理结果
            for (Sms sms : smsToSend) {
                processSmsSending(sms);
            }

        } catch (Exception e) {
            log.error("短信调度执行失败", e);
            throw new RuntimeException("获取待发送短信失败", e);
        }
    }

    /**
     * 获取待发送短信列表（原有方法优化）
     */
    public List<Sms> scheduleSms() {
        try {
            Date now = new Date();
            log.info("开始查询待发送短信，当前时间：{}", now);

            // 使用更高效的查询方式，直接在数据库层面过滤
            LambdaQueryWrapper<Sms> wrapper = new LambdaQueryWrapper<>(Sms.class);
            wrapper.eq(Sms::getIsSent, 0)
                    .isNull(Sms::getIsMerged)
                    .le(Sms::getSendTime, now); // 添加时间条件减少内存计算

            List<Sms> smsList = smsService.list(wrapper);
            log.info("查询到{}条符合条件的短信", smsList.size());
            return smsList;

        } catch (Exception e) {
            log.error("获取待发送短信失败", e);
            throw new RuntimeException("获取待发送短信失败", e);
        }
    }

    /**
     * 处理单条短信发送
     */
    private void processSmsSending(Sms sms) {
        try {
            log.debug("开始发送短信[ID={}]，接收人：{}", sms.getSmsId(), sms.getRecipientPhoneNumber());

            // 1. 发送短信 TODO 测试环境日志代替,正式环境放开代码
            log.info("短信发送成功日志,代替测试环境发送短信成功:{}", sms);
//            SmsSdkRequest smsSdkRequest = new SmsSdkRequest();
//            smsSdkRequest.setMobile(sms.getRecipientPhoneNumber());
//            smsSdkRequest.setContent(sms.getSmsContent());
//            SmsResult smsResult = smsSdkService.sendSms(smsSdkRequest);
//            String resultData = smsResult.getResultData();
//            if (!StringUtils.hasText(resultData)) {
//                log.warn("短信[ID={}]发送失败", sms.getSmsId());
//                return;
//            }

            // 2. 更新短信状态
            sms.setIsSent(1);
            smsService.updateById(sms);

            // 3. 记录发送日志
            smsSendRecordService.addRecord(sms);
            log.info("短信[ID={}]发送成功并已记录", sms.getSmsId());

        } catch (Exception e) {
            log.error("处理短信[ID={}]时发生异常", sms.getSmsId(), e);
            // 可以添加重试逻辑或错误记录
        }
    }

    @Value("${SendSms.url}")
    private String sendSmsUrl;
    /**
     * 发送短信
     */
    private Boolean sendSms(Sms sms) {
        JSONObject jsonObject = HttpClient.httpPostMethod(sendSmsUrl, JSON.toJSONString(sms));
        Map map = JSON.parseObject(String.valueOf(jsonObject), Map.class);
        Object success = map.get("success");
        System.err.println(success);
        if (success.equals(true)) {
            return true;
        } else {
            return false;
        }
    }

    public void scheduleSms2() {
    }
}
