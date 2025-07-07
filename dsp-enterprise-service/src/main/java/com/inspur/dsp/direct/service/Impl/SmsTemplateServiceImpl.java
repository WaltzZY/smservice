package com.inspur.dsp.direct.service.Impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.entity.sms.SmsTemplate;
import com.inspur.dsp.direct.service.SmsTemplateService;
import com.inspur.dsp.direct.dao.sms.SmsTemplateMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author 17074
* @description 针对表【sms_template(用于存储短信模板的信息)】的数据库操作Service实现
* @createDate 2025-05-22 14:39:19
*/
@Service
public class SmsTemplateServiceImpl extends ServiceImpl<SmsTemplateMapper, SmsTemplate>
    implements SmsTemplateService{
    @Resource
    private SmsTemplateMapper smsTemplateMapper;

    @Override
    public SmsTemplate selectTemplateText(Integer messageTemplateId) {
//      根据规则来获取短信模板
        SmsTemplate smsTemplate = smsTemplateMapper.selectTemplateText(messageTemplateId);
        return smsTemplate;
    }
}




