package com.inspur.dsp.direct.entity.sms;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 用于存储由于业务活动发生，依据规则需要发送短信时，业务系统产生的表征业务活动的信息
 * @TableName sms_send_event
 */
@TableName(value ="sms_send_event")
@Data
public class SmsSendEvent implements Serializable {
    /**
     *
     */
    @TableId
    private String eventId;

    /**
     * 业务的代码，用于标识不同的业务类型
     */
    private String businessCode;

    /**
     * 提醒的类别，限定为待办提醒类或流程相关者通知类
     */
    private String reminderCategory;

    /**
     * 能够唯一标识当前处理业务对象的字符串，如目录编码、资源编码等
     */
    private String businessPrimaryKey;

    /**
     * 业务当前所处的环节，例如申请审核的待审核环节
     */
    private String currentStep;

    /**
     * 在当前环节上所进行的操作，如审核通过、驳回等
     */
    private String currentOperation;

    /**
     * 操作用户的唯一标识符
     */
    private String operatorId;

    /**
     * 操作用户的姓名
     */
    private String operatorName;

    /**
     * 进行操作的时间，记录操作发生的具体时刻
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operationTime;

    /**
     * 流程的标识符，用于确定相关业务流程
     */
    private String processIdentifier;

    /**
     * 状态
     */
    private String extendParms;

    /**
     * 提醒人员类别：
     * 0 省级业务部门
     * 1 省级主管机构
     * 2 部门业务司局
     * 3 部门主管机构
     * 同一个模板，多个提醒人员，可以以“,”隔开
     */
    private String roleType;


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
        SmsSendEvent other = (SmsSendEvent) that;
        return (this.getEventId() == null ? other.getEventId() == null : this.getEventId().equals(other.getEventId()))
            && (this.getBusinessCode() == null ? other.getBusinessCode() == null : this.getBusinessCode().equals(other.getBusinessCode()))
            && (this.getReminderCategory() == null ? other.getReminderCategory() == null : this.getReminderCategory().equals(other.getReminderCategory()))
            && (this.getBusinessPrimaryKey() == null ? other.getBusinessPrimaryKey() == null : this.getBusinessPrimaryKey().equals(other.getBusinessPrimaryKey()))
            && (this.getCurrentStep() == null ? other.getCurrentStep() == null : this.getCurrentStep().equals(other.getCurrentStep()))
            && (this.getCurrentOperation() == null ? other.getCurrentOperation() == null : this.getCurrentOperation().equals(other.getCurrentOperation()))
            && (this.getOperatorId() == null ? other.getOperatorId() == null : this.getOperatorId().equals(other.getOperatorId()))
            && (this.getOperatorName() == null ? other.getOperatorName() == null : this.getOperatorName().equals(other.getOperatorName()))
            && (this.getOperationTime() == null ? other.getOperationTime() == null : this.getOperationTime().equals(other.getOperationTime()))
            && (this.getProcessIdentifier() == null ? other.getProcessIdentifier() == null : this.getProcessIdentifier().equals(other.getProcessIdentifier()))
            && (this.getExtendParms() == null ? other.getExtendParms() == null : this.getExtendParms().equals(other.getExtendParms()) );
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getEventId() == null) ? 0 : getEventId().hashCode());
        result = prime * result + ((getBusinessCode() == null) ? 0 : getBusinessCode().hashCode());
        result = prime * result + ((getReminderCategory() == null) ? 0 : getReminderCategory().hashCode());
        result = prime * result + ((getBusinessPrimaryKey() == null) ? 0 : getBusinessPrimaryKey().hashCode());
        result = prime * result + ((getCurrentStep() == null) ? 0 : getCurrentStep().hashCode());
        result = prime * result + ((getCurrentOperation() == null) ? 0 : getCurrentOperation().hashCode());
        result = prime * result + ((getOperatorId() == null) ? 0 : getOperatorId().hashCode());
        result = prime * result + ((getOperatorName() == null) ? 0 : getOperatorName().hashCode());
        result = prime * result + ((getOperationTime() == null) ? 0 : getOperationTime().hashCode());
        result = prime * result + ((getProcessIdentifier() == null) ? 0 : getProcessIdentifier().hashCode());
        result = prime * result + ((getExtendParms() == null) ? 0 : getExtendParms().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", eventId=").append(eventId);
        sb.append(", businessCode=").append(businessCode);
        sb.append(", reminderCategory=").append(reminderCategory);
        sb.append(", businessPrimaryKey=").append(businessPrimaryKey);
        sb.append(", currentStep=").append(currentStep);
        sb.append(", currentOperation=").append(currentOperation);
        sb.append(", operatorId=").append(operatorId);
        sb.append(", operatorName=").append(operatorName);
        sb.append(", operationTime=").append(operationTime);
        sb.append(", processIdentifier=").append(processIdentifier);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append(", extendParms=").append(extendParms);
        sb.append("]");
        return sb.toString();
    }
}
