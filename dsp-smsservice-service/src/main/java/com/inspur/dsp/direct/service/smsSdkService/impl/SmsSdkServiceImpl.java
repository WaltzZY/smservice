package com.inspur.dsp.direct.service.smsSdkService.impl;

import com.inspur.dsp.direct.entity.bo.SmsSdkRequest;
import com.inspur.dsp.direct.service.smsSdkService.SmsSdkService;
import gov.zwfw.iam.client.TacsHttpClient;
import gov.zwfw.iam.exception.TacsException;
import gov.zwfw.iam.sms.client.TacsSmsClient;
import gov.zwfw.iam.sms.request.SmsRequest;
import gov.zwfw.iam.sms.response.SmsResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class SmsSdkServiceImpl implements SmsSdkService {

    @Value("${gov.iam.certificate-address}")
    private String certificateAddress;

    @Value("${gov.iam.service-address}")
    private String serviceAddress;

    @Value("${gov.iam.sms-biz-code}")
    private String bizCode;

    @Override
    public SmsResult sendSms(SmsSdkRequest sdkRequest) throws TacsException {
        TacsHttpClient.init(certificateAddress,serviceAddress);
        TacsSmsClient smsClient = TacsSmsClient.getInstance();
        SmsRequest request = new SmsRequest();
        request.setMobile(sdkRequest.getMobile());
        request.setBizCode(bizCode);
        Map<String, String> map = new HashMap<String, String>();
        map.put("content",sdkRequest.getContent());
        request.setParams(map);
        return smsClient.sendSms(request);
    }
}
