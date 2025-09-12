package com.inspur.dsp.direct.service;

import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.vo.RecipientInfo;
import com.inspur.dsp.direct.entity.vo.Supervision;

import java.util.List;
import java.util.Map;

public interface BusinessSystemApiClient {


    List<RecipientInfo> getRecipientInfo(SmsSendEvent smsSendEvent, SmsRule selectrule);

    Supervision Supervisor();
}
