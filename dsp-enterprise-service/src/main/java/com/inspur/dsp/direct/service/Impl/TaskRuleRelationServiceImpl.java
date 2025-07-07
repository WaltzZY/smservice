package com.inspur.dsp.direct.service.Impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.entity.sms.TaskRuleRelation;
import com.inspur.dsp.direct.service.TaskRuleRelationService;
import com.inspur.dsp.direct.dao.sms.TaskRuleRelationMapper;
import org.springframework.stereotype.Service;

/**
* @author 17074
* @description 针对表【task_rule_relation(用于处理任务和规则之间多对多的关系)】的数据库操作Service实现
* @createDate 2025-05-22 14:39:19
*/
@Service
public class TaskRuleRelationServiceImpl extends ServiceImpl<TaskRuleRelationMapper, TaskRuleRelation>
    implements TaskRuleRelationService{

}




