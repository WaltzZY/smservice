package com.inspur.dsp.direct.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.inspur.dsp.direct.entity.sms.SmsTemplate;

/**
* @author 17074
* @description 针对表【sms_template(用于存储短信模板的信息)】的数据库操作Service
* @createDate 2025-05-22 14:39:19
*/
public interface SmsTemplateService extends IService<SmsTemplate> {

    SmsTemplate selectTemplateText(Integer messageTemplateId);
}
