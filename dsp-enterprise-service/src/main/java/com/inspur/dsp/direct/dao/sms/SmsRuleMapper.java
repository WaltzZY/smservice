package com.inspur.dsp.direct.dao.sms;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.TaskRuleRelation;

import java.util.List;

/**
* @author 17074
* @description 针对表【sms_rule(存储短信生成、发送的条件、时机、内容模板等方面的通用信息)】的数据库操作Mapper
* @createDate 2025-05-22 14:39:19
* @Entity sms.sms.SmsRule
*/
public interface SmsRuleMapper extends BaseMapper<SmsRule> {


    SmsRule list(String ruleId);


    SmsRule selectrule(String ruleId);
}




