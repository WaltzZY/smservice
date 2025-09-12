package com.inspur.dsp.direct.service.smsSdkService;

import com.inspur.dsp.direct.entity.bo.SmsSdkRequest;
import gov.zwfw.iam.exception.TacsException;
import gov.zwfw.iam.sms.request.SmsRequest;
import gov.zwfw.iam.sms.response.SmsResult;

public interface SmsSdkService {

    SmsResult sendSms (SmsSdkRequest smsRequest) throws TacsException;
}
