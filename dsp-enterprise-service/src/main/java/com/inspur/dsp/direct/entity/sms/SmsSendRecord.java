package com.inspur.dsp.direct.entity.sms;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用于记录短信的发送信息
 * @TableName sms_send_record
 */
@TableName(value ="sms_send_record")
@Data
public class SmsSendRecord implements Serializable {
    /**
     *
     */
    @TableId
    private String recordId;

    /**
     * 关联的短信的 ID，关联到 sms 表的 sms_id
     */
    private String smsId;

    /**
     * 短信的发送时间，记录短信实际发送的时刻
     */
    private Date sendTime;

    /**
     * 短信的发送结果，分为成功和失败
     */
    private Object sendResult;

    /**
     * 发送失败原因，发送成功时该字段为空
     */
    private String failureReason;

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
        SmsSendRecord other = (SmsSendRecord) that;
        return (this.getRecordId() == null ? other.getRecordId() == null : this.getRecordId().equals(other.getRecordId()))
            && (this.getSmsId() == null ? other.getSmsId() == null : this.getSmsId().equals(other.getSmsId()))
            && (this.getSendTime() == null ? other.getSendTime() == null : this.getSendTime().equals(other.getSendTime()))
            && (this.getSendResult() == null ? other.getSendResult() == null : this.getSendResult().equals(other.getSendResult()))
            && (this.getFailureReason() == null ? other.getFailureReason() == null : this.getFailureReason().equals(other.getFailureReason()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getRecordId() == null) ? 0 : getRecordId().hashCode());
        result = prime * result + ((getSmsId() == null) ? 0 : getSmsId().hashCode());
        result = prime * result + ((getSendTime() == null) ? 0 : getSendTime().hashCode());
        result = prime * result + ((getSendResult() == null) ? 0 : getSendResult().hashCode());
        result = prime * result + ((getFailureReason() == null) ? 0 : getFailureReason().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", recordId=").append(recordId);
        sb.append(", smsId=").append(smsId);
        sb.append(", sendTime=").append(sendTime);
        sb.append(", sendResult=").append(sendResult);
        sb.append(", failureReason=").append(failureReason);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}
