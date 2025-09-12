package com.inspur.dsp.direct.dao.sms;
import java.util.Collection;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
* @author 17074
* @description 针对表【sms_send_event(用于存储由于业务活动发生，依据规则需要发送短信时，业务系统产生的表征业务活动的信息)】的数据库操作Mapper
* @createDate 2025-05-22 14:39:19
* @Entity sms.sms.SmsSendEvent
*/
public interface SmsSendEventMapper extends BaseMapper<SmsSendEvent> {


    List<SmsSendEvent> selectAllByEventIdIn(@Param("eventIdCollection")Collection<String> eventIdCollection);

}




