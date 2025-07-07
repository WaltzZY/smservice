package com.inspur.dsp.direct.service.Impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.entity.sms.Task;
import com.inspur.dsp.direct.service.TaskService;
import com.inspur.dsp.direct.dao.sms.TaskMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.text.SimpleDateFormat;

/**
* @author 17074
* @description 针对表【task(用于存储任务的相关信息，用于定期执行短信生成任务)】的数据库操作Service实现
* @createDate 2025-05-22 14:39:19
*/
@Service
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task>
    implements TaskService {


    @Override
    public List<Task> getDueTasks(Date date) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        List<Task> allPendingTasks = list(wrapper);
        List<Task> dueTasks = new ArrayList<>();
        SimpleDateFormat fmt = new SimpleDateFormat("HH:mm:ss");
        String nowStr = fmt.format(date);
        for (Task task : allPendingTasks) {
            List<String> times = JSON.parseArray(task.getExecutionTimes(), String.class);
            if (task.getExecutionMode().equals("实时")){
                dueTasks.add(task);
                break;
            }else {
                for (String timeStr : times) {
                    if (nowStr.equals(timeStr)) {
                        dueTasks.add(task);
                        break;
                    }
                }
            }
        }
        return dueTasks;
    }
}




