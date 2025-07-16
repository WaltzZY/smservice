package com.inspur.dsp.direct.service.Impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.dsp.direct.common.HttpClient;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsSendRecord;
import com.inspur.dsp.direct.entity.sms.Task;
import com.inspur.dsp.direct.service.SmsRuleService;
import com.inspur.dsp.direct.service.SmsSendRecordService;
import com.inspur.dsp.direct.service.SmsService;
import com.inspur.dsp.direct.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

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
    public void scheduleSms() {
            Date now = new Date();
        List<Sms> dueSms = smsService.getDueSms(now);
        for (Sms sms : dueSms) {
            try {
                // 发送短信
                Boolean result = sendSms(sms);
                if (result) {
                    // 更新短信状态为已发送
                    sms.setIsSent(1);
                    smsService.updateById(sms);
                    smsSendRecordService.addRecord(sms);
                }
            } catch (Exception e) {
                logger.error("发送短信失败: {}", sms.getSmsId(), e);
            }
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
