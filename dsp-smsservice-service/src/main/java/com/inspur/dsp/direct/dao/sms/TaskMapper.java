package com.inspur.dsp.direct.dao.sms;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.inspur.dsp.direct.entity.sms.Task;

import java.util.List;

/**
* @author 17074
* @description 针对表【task(用于存储任务的相关信息，用于定期执行短信生成任务)】的数据库操作Mapper
* @createDate 2025-05-22 14:39:19
* @Entity sms.sms.Task
*/
public interface TaskMapper extends BaseMapper<Task> {

    List<Task> list();

}




