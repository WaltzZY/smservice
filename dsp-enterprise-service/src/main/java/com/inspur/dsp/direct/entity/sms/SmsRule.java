package com.inspur.dsp.direct.entity.sms;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 存储短信生成、发送的条件、时机、内容模板等方面的通用信息
 * @TableName sms_rule
 */
@TableName(value ="sms_rule")
@Data
public class SmsRule implements Serializable {
    /**
     *
     */
    @TableId
    private String ruleId;

    /**
     * 规则的编码，用于唯一标识该规则
     */
    private String ruleCode;

    /**
     * 规则的名称，方便识别规则用途
     */
    private String ruleName;

    /**
     * 规则的类别，包括待办提醒类、流程相关者通知类、督导提醒类、合并类、发送类
     */
    private Object category;

    /**
     * 提醒规则的描述信息，用于解释规则的具体逻辑和作用
     */
    private String reminderRuleDescription;

    /**
     * 提醒规则的状态，分为启用和禁用
     */
    private Object reminderRuleStatus;

    /**
     * 关联的消息模板的 ID，关联到 sms_template 表的 template_id
     */
    private String messageTemplateId;

    /**
     * 业务的代码，用于标识与该规则相关的业务类型
     */
    private String businessCode;

    /**
     * 流程的标识符，用于确定相关业务流程
     */
    private String processIdentifier;

    /**
     * 业务环节，如申请、审核等
     */
    private String step;

    /**
     * 业务操作，如提交、审批等
     */
    private String operation;

    /**
     * 规则的参数，如停留时长等
     */
    private String parameterS;

    /**
     * 合并规则，如按接收人、提醒类别合并
     */
    private String mergeRule;

    /**
     * 短信发送时间模式，分为实时、定时
     */
    private Object sendTimeMode;

    /**
     * 定时模式的具体类型，当 send_time_mode 为定时时有效
     */
    private Object timingType;

    /**
     * 时间集合
     */
    private String specificTime;

    private String roleType;
    private String url;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        SmsRule other = (SmsRule) that;
        return (this.getRuleId() == null ? other.getRuleId() == null : this.getRuleId().equals(other.getRuleId()))
            && (this.getRuleCode() == null ? other.getRuleCode() == null : this.getRuleCode().equals(other.getRuleCode()))
            && (this.getRuleName() == null ? other.getRuleName() == null : this.getRuleName().equals(other.getRuleName()))
            && (this.getCategory() == null ? other.getCategory() == null : this.getCategory().equals(other.getCategory()))
            && (this.getReminderRuleDescription() == null ? other.getReminderRuleDescription() == null : this.getReminderRuleDescription().equals(other.getReminderRuleDescription()))
            && (this.getReminderRuleStatus() == null ? other.getReminderRuleStatus() == null : this.getReminderRuleStatus().equals(other.getReminderRuleStatus()))
            && (this.getMessageTemplateId() == null ? other.getMessageTemplateId() == null : this.getMessageTemplateId().equals(other.getMessageTemplateId()))
            && (this.getBusinessCode() == null ? other.getBusinessCode() == null : this.getBusinessCode().equals(other.getBusinessCode()))
            && (this.getProcessIdentifier() == null ? other.getProcessIdentifier() == null : this.getProcessIdentifier().equals(other.getProcessIdentifier()))
            && (this.getStep() == null ? other.getStep() == null : this.getStep().equals(other.getStep()))
            && (this.getOperation() == null ? other.getOperation() == null : this.getOperation().equals(other.getOperation()))
            && (this.getParameterS() == null ? other.getParameterS() == null : this.getParameterS().equals(other.getParameterS()))
            && (this.getMergeRule() == null ? other.getMergeRule() == null : this.getMergeRule().equals(other.getMergeRule()))
            && (this.getSendTimeMode() == null ? other.getSendTimeMode() == null : this.getSendTimeMode().equals(other.getSendTimeMode()))
            && (this.getTimingType() == null ? other.getTimingType() == null : this.getTimingType().equals(other.getTimingType()))
            && (this.getSpecificTime() == null ? other.getSpecificTime() == null : this.getSpecificTime().equals(other.getSpecificTime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getRuleId() == null) ? 0 : getRuleId().hashCode());
        result = prime * result + ((getRuleCode() == null) ? 0 : getRuleCode().hashCode());
        result = prime * result + ((getRuleName() == null) ? 0 : getRuleName().hashCode());
        result = prime * result + ((getCategory() == null) ? 0 : getCategory().hashCode());
        result = prime * result + ((getReminderRuleDescription() == null) ? 0 : getReminderRuleDescription().hashCode());
        result = prime * result + ((getReminderRuleStatus() == null) ? 0 : getReminderRuleStatus().hashCode());
        result = prime * result + ((getMessageTemplateId() == null) ? 0 : getMessageTemplateId().hashCode());
        result = prime * result + ((getBusinessCode() == null) ? 0 : getBusinessCode().hashCode());
        result = prime * result + ((getProcessIdentifier() == null) ? 0 : getProcessIdentifier().hashCode());
        result = prime * result + ((getStep() == null) ? 0 : getStep().hashCode());
        result = prime * result + ((getOperation() == null) ? 0 : getOperation().hashCode());
        result = prime * result + ((getParameterS() == null) ? 0 : getParameterS().hashCode());
        result = prime * result + ((getMergeRule() == null) ? 0 : getMergeRule().hashCode());
        result = prime * result + ((getSendTimeMode() == null) ? 0 : getSendTimeMode().hashCode());
        result = prime * result + ((getTimingType() == null) ? 0 : getTimingType().hashCode());
        result = prime * result + ((getSpecificTime() == null) ? 0 : getSpecificTime().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ruleId=").append(ruleId);
        sb.append(", ruleCode=").append(ruleCode);
        sb.append(", ruleName=").append(ruleName);
        sb.append(", category=").append(category);
        sb.append(", reminderRuleDescription=").append(reminderRuleDescription);
        sb.append(", reminderRuleStatus=").append(reminderRuleStatus);
        sb.append(", messageTemplateId=").append(messageTemplateId);
        sb.append(", businessCode=").append(businessCode);
        sb.append(", processIdentifier=").append(processIdentifier);
        sb.append(", step=").append(step);
        sb.append(", operation=").append(operation);
        sb.append(", parameterS=").append(parameterS);
        sb.append(", mergeRule=").append(mergeRule);
        sb.append(", sendTimeMode=").append(sendTimeMode);
        sb.append(", timingType=").append(timingType);
        sb.append(", specificTime=").append(specificTime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}
