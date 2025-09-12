package com.inspur.dsp.direct.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.Task;
import com.inspur.dsp.direct.entity.sms.TaskRuleRelation;

import java.util.List;

/**
* @author 17074
* @description 针对表【sms_rule(存储短信生成、发送的条件、时机、内容模板等方面的通用信息)】的数据库操作Service
* @createDate 2025-05-22 14:39:19
*/
public interface SmsRuleService extends IService<SmsRule> {

    void byrule(Task task);
}
