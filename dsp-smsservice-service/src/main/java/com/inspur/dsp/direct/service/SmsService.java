package com.inspur.dsp.direct.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.entity.vo.RecipientInfo;
import com.inspur.dsp.direct.entity.vo.Supervision;

import java.text.ParseException;
import java.util.Date;
import java.util.List;


/**
* @author 17074
* @description 针对表【sms(用于存储通过一定规则生成的短信内容及接收者信息)】的数据库操作Service
* @createDate 2025-05-22 14:39:19
*/
public interface SmsService extends IService<Sms> {

    void saveSms(SmsRule selectrule, List<SmsSendEvent> smsSendEvents);



    List<Sms> getDueSms(Date now);

    void addSms(SmsRule selectrule, Supervision supervisor);


    void merge(SmsRule selectrule);

    void merge2(SmsRule selectrule);

    void merge3(SmsRule selectrule);
}


