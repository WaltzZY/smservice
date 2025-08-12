package com.inspur.dsp.direct.service.Impl;
import java.util.Date;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.dao.sms.SmsSendEventMapper;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.service.SmsSendEventService;
import com.inspur.dsp.direct.service.SmsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * @author 17074
 * @description 针对表【sms_send_event(用于存储由于业务活动发生，依据规则需要发送短信时，业务系统产生的表征业务活动的信息)】的数据库操作Service实现
 * @createDate 2025-05-22 14:39:19
 */
@Service
public class SmsSendEventServiceImpl extends ServiceImpl<SmsSendEventMapper, SmsSendEvent>
        implements SmsSendEventService {
    private static final Logger logger = LoggerFactory.getLogger(SmsSendEventServiceImpl.class);

    @Resource
    private SmsSendEventMapper smsSendEventMapper;
    @Resource
    private SmsService smsService;

    @Override
    public int add(SmsSendEvent smsSendEvent) {
        logger.info("Adding SMS event: {}", smsSendEvent);
        //        添加短信事件
        if (smsSendEvent.getEventId() == null || smsSendEvent.getEventId().isEmpty()) {
            smsSendEvent.setEventId(UUID.randomUUID().toString());
            logger.info("Generated new event ID: {}", smsSendEvent.getEventId());
        }
        int result = smsSendEventMapper.insert(smsSendEvent);
        logger.info("Insert result: {}", result);
        return result;
    }

//    TODO：督导提醒类不需要查询事件

    @Override
    public void selectevent(SmsRule selectrule) {
        logger.info("Selecting events for rule: {}", selectrule);
        // 根据获取的规则来查找事件
        LambdaQueryWrapper<SmsSendEvent> SmsSendEventWrapper = new LambdaQueryWrapper<>();
        SmsSendEventWrapper.eq(SmsSendEvent::getBusinessCode, selectrule.getBusinessCode())
//                            业务流程代码
                .eq(SmsSendEvent::getProcessIdentifier, selectrule.getProcessIdentifier())
//                             流程标识符
                .eq(SmsSendEvent::getCurrentStep, selectrule.getStep())
//                             业务环节
                .eq(SmsSendEvent::getReminderCategory, selectrule.getCategory())
//                             提醒类别
                .eq(SmsSendEvent::getRoleType, selectrule.getRoleType())

                .eq(SmsSendEvent::getCurrentOperation, selectrule.getOperation());

        List<SmsSendEvent> smsSendEvents = smsSendEventMapper.selectList(SmsSendEventWrapper);
        smsService.saveSms(selectrule, smsSendEvents);
    }
}




