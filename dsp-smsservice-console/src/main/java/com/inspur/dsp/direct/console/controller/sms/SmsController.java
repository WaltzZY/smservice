package com.inspur.dsp.direct.console.controller.sms;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inspur.dsp.direct.annotation.RespAdvice;
import com.inspur.dsp.direct.entity.bo.SmsSdkRequest;
import com.inspur.dsp.direct.service.smsSdkService.SmsSdkService;
import gov.zwfw.iam.exception.TacsException;
import gov.zwfw.iam.sms.response.SmsResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Sms")
@Slf4j
public class SmsController {

    @Autowired
    private SmsSdkService smsSdkService;

    @PostMapping("/testSend")
    @RespAdvice
    public SmsResult testSend(@RequestBody SmsSdkRequest sdkRequest) throws TacsException, JsonProcessingException {
       log.info("发送短信：{}",sdkRequest);
        return smsSdkService.sendSms(sdkRequest);
    }
}
