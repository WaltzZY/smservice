package com.inspur.dsp.direct.service.Impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.entity.sms.Sms;
import com.inspur.dsp.direct.entity.sms.SmsSendRecord;
import com.inspur.dsp.direct.service.SmsSendRecordService;
import com.inspur.dsp.direct.dao.sms.SmsSendRecordMapper;
import jdk.nashorn.internal.ir.annotations.Reference;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.UUID;

/**
 * @author 17074
 * @description 针对表【sms_send_record(用于记录短信的发送信息)】的数据库操作Service实现
 * @createDate 2025-05-22 14:39:19
 */
@Service
public class SmsSendRecordServiceImpl extends ServiceImpl<SmsSendRecordMapper, SmsSendRecord>
        implements SmsSendRecordService {
    @Resource
    private SmsSendRecordMapper smsSendRecordMapper;

    @Override
    public void addRecord(Sms sms) {
//        添加日志
        SmsSendRecord smsSendRecord = new SmsSendRecord();
        smsSendRecord.setRecordId(UUID.randomUUID().toString());
        smsSendRecord.setSmsId(sms.getSmsId());
        smsSendRecord.setSendTime(new Date());
        smsSendRecordMapper.insert(smsSendRecord);
    }
}




