package com.inspur.dsp.direct.service.Impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.dsp.direct.common.HttpClient;
import com.inspur.dsp.direct.entity.sms.SmsRule;
import com.inspur.dsp.direct.entity.sms.SmsSendEvent;
import com.inspur.dsp.direct.entity.vo.RecipientInfo;
import com.inspur.dsp.direct.entity.vo.Supervision;
import com.inspur.dsp.direct.service.BusinessSystemApiClient;
import com.sun.xml.internal.bind.v2.TODO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class BusinessSystemApiClientImpl implements BusinessSystemApiClient {
    @Value("${governance.url}")
    private String governanceUrl;

    @Override
    public List<RecipientInfo> getRecipientInfo(SmsSendEvent smsSendEvent , SmsRule selectrule ) {
        try {
            // 构建请求参数
            Map<String, Object> requestParams = new HashMap<>();
            requestParams.put("businessPrimaryKey", smsSendEvent.getBusinessPrimaryKey());
            requestParams.put("currentStep", smsSendEvent.getCurrentStep());
            requestParams.put("currentOperation", smsSendEvent.getCurrentOperation());
            requestParams.put("processIdentifier", smsSendEvent.getProcessIdentifier());
            requestParams.put("extendParms", smsSendEvent.getExtendParms());
            requestParams.put("roleType", smsSendEvent.getRoleType());

            // 将请求参数转换为JSON字符串
            String jsonRequest = JSON.toJSONString(requestParams);

            // 构建完整的API URL
            String apiUrl = selectrule.getUrl();

            // 调用HTTP客户端发送POST请求
            JSONArray response = HttpClient.httpPostMethods(apiUrl, jsonRequest);
            // 临时数组
            List<RecipientInfo> infos = new ArrayList<>();
            // 解析响应数据
            if (response != null && !response.isEmpty()) {
                System.err.println(response);
                infos = JSON.parseArray(String.valueOf(response), RecipientInfo.class);
            }
            if (!infos.isEmpty()) {
                return infos;
            }

               /* JSONArray dataArray = rootObj.getJSONArray("data");
                if (dataArray != null) {
                    List<RecipientInfo> infos = dataArray.toJavaList(RecipientInfo.class);
                    System.err.println(infos);
                    return dataArray.toJavaList(RecipientInfo.class);
                }*/

            // 如果请求失败，返回空列表
            return new ArrayList<>();
        } catch (Exception e) {
            // 记录异常并返回空列表
            log.error("Failed to get recipient info", e);
            return new ArrayList<>();
        }
    }

    @Override
    public Supervision Supervisor() {
        // TODO: 实现实际的业务系统API调用
        // 这里使用模拟数据，实际项目中需要调用真实的业务系统API
        Supervision supervision = new Supervision("张三", "13800138000", "USER_LOGIN", "USER_MANAGE", "督导提醒类");
        return supervision;
    }
}
