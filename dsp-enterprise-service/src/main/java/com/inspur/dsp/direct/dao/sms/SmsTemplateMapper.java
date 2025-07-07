package com.inspur.dsp.direct.dao.sms;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.inspur.dsp.direct.entity.sms.SmsTemplate;

/**
* @author 17074
* @description 针对表【sms_template(用于存储短信模板的信息)】的数据库操作Mapper
* @createDate 2025-05-22 14:39:19
* @Entity sms.sms.SmsTemplate
*/
public interface SmsTemplateMapper extends BaseMapper<SmsTemplate> {


    SmsTemplate selectTemplateText(Integer messageTemplateId);
}




