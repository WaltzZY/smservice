package com.inspur.dsp.direct.entity.sms;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用于存储通过一定规则生成的短信内容及接收者信息
 * @TableName sms
 */
@TableName(value ="sms")
@Data
public class Sms implements Serializable {
    /**
     *
     */
    @TableId
    private String smsId;

    /**
     * 接收人的手机号码，用于指定短信接收对象
     */
    private String recipientPhoneNumber;

    /**
     * 接收人的姓名
     */
    private String recipientName;

    /**
     * 短信的内容
     */
    private String smsContent;

    /**
     * 短信的创建时间，记录短信生成的时刻
     */
    private Date creationTime;

    /**
     * 关联的业务标识，关联到 sms_send_event 表的 business_primary_key
     */
    private String associatedBusinessIdentifier;

    /**
     * 是否已经发送的标记，0 表示未发送，1 表示已发送
     */
    private Integer isSent;

    /**
     * 业务代码，用于标识相关业务类型
     */
    private String businessCode;

    /**
     * 是否合并字段，0 表示未合并，1 表示合并
     */
    private Integer isMerged;

    /**
     * 发送时间字段，记录短信计划发送时间
     */
    private Date sendTime;

    /**
     * 提醒的类别，限定为待办提醒类或流程相关者通知类
     */
    private Object reminderCategory;



    /**
     * 步骤
     */
    private String step;
    /**
     * 步骤操作
     */
    private String operation;

    private String processIdentifier;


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
        Sms other = (Sms) that;
        return (this.getSmsId() == null ? other.getSmsId() == null : this.getSmsId().equals(other.getSmsId()))
            && (this.getRecipientPhoneNumber() == null ? other.getRecipientPhoneNumber() == null : this.getRecipientPhoneNumber().equals(other.getRecipientPhoneNumber()))
            && (this.getRecipientName() == null ? other.getRecipientName() == null : this.getRecipientName().equals(other.getRecipientName()))
            && (this.getSmsContent() == null ? other.getSmsContent() == null : this.getSmsContent().equals(other.getSmsContent()))
            && (this.getCreationTime() == null ? other.getCreationTime() == null : this.getCreationTime().equals(other.getCreationTime()))
            && (this.getAssociatedBusinessIdentifier() == null ? other.getAssociatedBusinessIdentifier() == null : this.getAssociatedBusinessIdentifier().equals(other.getAssociatedBusinessIdentifier()))
            && (this.getIsSent() == null ? other.getIsSent() == null : this.getIsSent().equals(other.getIsSent()))
            && (this.getBusinessCode() == null ? other.getBusinessCode() == null : this.getBusinessCode().equals(other.getBusinessCode()))
            && (this.getIsMerged() == null ? other.getIsMerged() == null : this.getIsMerged().equals(other.getIsMerged())) && (this.getSendTime() == null ? other.getSendTime() == null : this.getSendTime().equals(other.getSendTime()))
            && (this.getReminderCategory() == null ? other.getReminderCategory() == null : this.getReminderCategory().equals(other.getReminderCategory()))
                && (this.getStep() == null ? other.getStep() == null : this.getStep().equals(other.getStep()))
                && (this.getOperation() == null ? other.getOperation() == null : this.getOperation().equals(other.getOperation()))
            && (this.getProcessIdentifier() == null ? other.getProcessIdentifier() == null : this.getProcessIdentifier().equals(other.getProcessIdentifier()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getSmsId() == null) ? 0 : getSmsId().hashCode());
        result = prime * result + ((getRecipientPhoneNumber() == null) ? 0 : getRecipientPhoneNumber().hashCode());
        result = prime * result + ((getRecipientName() == null) ? 0 : getRecipientName().hashCode());
        result = prime * result + ((getSmsContent() == null) ? 0 : getSmsContent().hashCode());
        result = prime * result + ((getCreationTime() == null) ? 0 : getCreationTime().hashCode());
        result = prime * result + ((getAssociatedBusinessIdentifier() == null) ? 0 : getAssociatedBusinessIdentifier().hashCode());
        result = prime * result + ((getIsSent() == null) ? 0 : getIsSent().hashCode());
        result = prime * result + ((getBusinessCode() == null) ? 0 : getBusinessCode().hashCode());
        result = prime * result + ((getIsMerged() == null) ? 0 : getIsMerged().hashCode());
        result = prime * result + ((getSendTime() == null) ? 0 : getSendTime().hashCode());
        result = prime * result + ((getReminderCategory() == null) ? 0 : getReminderCategory().hashCode());
        result = prime * result + ((getStep() == null) ? 0 : getStep().hashCode());
        result = prime * result + ((getOperation() == null) ? 0 : getOperation().hashCode());
        result = prime * result + ((getProcessIdentifier() == null) ? 0 : getProcessIdentifier().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", smsId=").append(smsId);
        sb.append(", recipientPhoneNumber=").append(recipientPhoneNumber);
        sb.append(", recipientName=").append(recipientName);
        sb.append(", smsContent=").append(smsContent);
        sb.append(", creationTime=").append(creationTime);
        sb.append(", associatedBusinessIdentifier=").append(associatedBusinessIdentifier);
        sb.append(", isSent=").append(isSent);
        sb.append(", businessCode=").append(businessCode);
        sb.append(", isMerged=").append(isMerged);
        sb.append(", sendTime=").append(sendTime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append(", reminderCategory=").append(reminderCategory);
        sb.append(", step=").append(step);
        sb.append(", operation=").append(operation);
        sb.append(", processIdentifier=").append(processIdentifier);
        sb.append("]");
        return sb.toString();
    }
}
