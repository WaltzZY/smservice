package com.inspur.dsp.direct.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;

import java.util.Map;

/**
* @author 17074
* @description 针对表【sms_send_event(用于存储由于业务活动发生，依据规则需要发送短信时，业务系统产生的表征业务活动的信息)】的数据库操作Service
* @createDate 2025-05-22 14:39:19
*/
public interface SmsSendEventService extends IService<SmsSendEvent> {


    int add(SmsSendEvent smsSendEvent);

    void selectevent(SmsRule selectrule);

}
