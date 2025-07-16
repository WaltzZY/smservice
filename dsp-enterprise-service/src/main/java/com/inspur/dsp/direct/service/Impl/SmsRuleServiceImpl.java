package com.inspur.dsp.direct.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.dao.sms.SmsRuleMapper;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.Task;
import com.inspur.dsp.direct.entity.sms.TaskRuleRelation;
import com.inspur.dsp.direct.entity.vo.Supervision;
import com.inspur.dsp.direct.service.SmsRuleService;
import com.inspur.dsp.direct.service.SmsSendEventService;
import com.inspur.dsp.direct.service.SmsService;
import com.inspur.dsp.direct.service.TaskRuleRelationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author 17074
 * @description 针对表【sms_rule(存储短信生成、发送的条件、时机、内容模板等方面的通用信息)】的数据库操作Service实现
 * @createDate 2025-05-22 14:39:19
 */
@Service
public class SmsRuleServiceImpl extends ServiceImpl<SmsRuleMapper, SmsRule> implements SmsRuleService {
    @Resource
    private SmsRuleMapper smsRuleMapper;
    @Resource
    private TaskRuleRelationService taskRuleRelationService;
    @Resource
    private SmsSendEventService smsSendEventService;

    @Resource
    private SmsService smsService;
    @Autowired
    private BusinessSystemApiClientImpl businessSystemApiClient;

    @Autowired
    private SmsTaskScheduler smsTaskScheduler;

    private static final String CATEGORY_PROCESS = "流程相关者通知类";
    private static final String CATEGORY_TODO = "待办提醒类";
    private static final String CATEGORY_SUPERVISION = "督导提醒类";
    private static final String CATEGORY_MERGE = "合并类";
    private static final String CATEGORY_SEND = "发送类";

    @Override
    public void byrule(Task task) {
        // 通过任务ID查找关联的规则
        LambdaQueryWrapper<TaskRuleRelation> objectLambdaQueryWrapper = new LambdaQueryWrapper<>();
        objectLambdaQueryWrapper.eq(TaskRuleRelation::getTaskId, task.getTaskId());
        objectLambdaQueryWrapper.orderByAsc(TaskRuleRelation::getExecutionOrder);
        List<TaskRuleRelation> taskRuleRelations = taskRuleRelationService.list(objectLambdaQueryWrapper);


        for (TaskRuleRelation relation : taskRuleRelations) {
            SmsRule selectrule = smsRuleMapper.selectrule(relation.getRuleId());

            switch (String.valueOf(selectrule.getCategory())) {
                case CATEGORY_PROCESS:
                case CATEGORY_TODO:
                    // 获取事件
                    smsSendEventService.selectevent(selectrule);
                    break;
                case CATEGORY_SUPERVISION:
                    // 外部请求参数
                    Supervision supervisor = businessSystemApiClient.Supervisor();
                    smsService.addSms(selectrule, supervisor);
                    break;
                case CATEGORY_MERGE:
                    if ("M0001".equals(selectrule.getRuleCode())) {
                        // M0001 规则的特殊处理
                        smsService.merge(selectrule);
                    } else if (selectrule.getProcessIdentifier().isEmpty() || selectrule.getStep().isEmpty() || selectrule.getOperation().isEmpty()) {
                        // M0002 规则的特殊处理
                        smsService.merge2(selectrule);
                    }

                    break;
                case CATEGORY_SEND:
                    smsTaskScheduler.scheduleSms();
                    break;
                default:
                    break;
            }
        }
    }
}




