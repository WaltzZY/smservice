package com.inspur.dsp.direct.entity.bo;

import lombok.Data;

/**
 * 短信发送请求体
 */
@Data
public class SmsSdkRequest {

    /**
     * 手机号
     */
    private String mobile;
    /**
     * 短信内容
     */
    private String content;
}
