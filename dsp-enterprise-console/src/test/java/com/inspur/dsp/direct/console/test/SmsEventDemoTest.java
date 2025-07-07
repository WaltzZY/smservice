package com.inspur.dsp.direct.console.test;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.service.SmsSendEventService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import java.util.Date;
import java.util.UUID;

@RunWith(SpringRunner.class)
@SpringBootTest
public class SmsEventDemoTest {
    @Autowired
    private SmsSendEventService smsSendEventService;
    @Test
    public void testCreateEvent_Success() throws Exception {
        // 准备测试数据
        SmsSendEvent event = createTestEvent();
        // 执行测试
        int add = smsSendEventService.add(event);
        if (add > 0){
            System.out.println("添加成功");
        }else{
            System.out.println("添加失败");
        }
    }

    private SmsSendEvent createTestEvent() {
        SmsSendEvent event = new SmsSendEvent();
         event.setEventId(UUID.randomUUID().toString());
        event.setBusinessCode("DATA_OPERATION");
        event.setReminderCategory("待办提醒类");
        event.setBusinessPrimaryKey("RESOURCE202403210001");
        event.setCurrentStep("申请");
        event.setCurrentOperation("审核通过");
        event.setOperatorId("user123");
        event.setOperatorName("张三");
        event.setOperationTime(new Date());
        event.setProcessIdentifier("DATA_APPROVAL");
        return event;
    }



}
