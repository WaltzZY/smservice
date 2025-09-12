package com.inspur.dsp.direct.console.controller.sms;
import com.inspur.dsp.direct.entity.sms.*;
import com.inspur.dsp.direct.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

//短信事件控制层

@RestController
@RequestMapping("/SmsSendEvent")
public class SmsSendEventController {
    private static final Logger logger = LoggerFactory.getLogger(SmsSendEventController.class);

    // 短信事件服务层
    @Autowired
    private SmsSendEventService smsSendEventService;
    //事件接收
    @RequestMapping(value = "/Receive", method = RequestMethod.POST)
    public Map<String, Object> createEvent(@RequestBody SmsSendEvent smsSendEvent) {
        logger.info("Received SMS event: {}", smsSendEvent);
        HashMap<String, Object> result = new HashMap<>();
        try {
            // 1. 业务事件触发阶段 - 保存事件
            boolean success = smsSendEventService.add(smsSendEvent) > 0;
            if (!success) {
                logger.error("保存事件失败");
                result.put("code", "500");
                result.put("msg", "保存事件失败");
                return result;
            }
            logger.info("保存事件成功");
            result.put("code", "200");
            result.put("msg", "成功");

        } catch (Exception e) {
            result.put("code", "500");
            result.put("msg", "处理失败：" + e.getMessage());
        }
        return result;
    }
}

