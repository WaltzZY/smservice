package com.inspur.dsp.direct.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.entity.sms.Task;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
* @author 17074
* @description 针对表【task(用于存储任务的相关信息，用于定期执行短信生成任务)】的数据库操作Service
* @createDate 2025-05-22 14:39:19
*/
public interface TaskService extends IService<Task> {


    List<Task> getDueTasks(Date now);
}
