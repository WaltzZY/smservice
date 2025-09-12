package com.inspur.dsp.direct.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsSendRecord;

/**
* @author 17074
* @description 针对表【sms_send_record(用于记录短信的发送信息)】的数据库操作Service
* @createDate 2025-05-22 14:39:19
*/
public interface SmsSendRecordService extends IService<SmsSendRecord> {

    void addRecord(Sms sms);
}
