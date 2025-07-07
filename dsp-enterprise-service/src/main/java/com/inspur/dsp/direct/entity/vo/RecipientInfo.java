package com.inspur.dsp.direct.entity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class RecipientInfo {

    private String userName;

    private String userPhone;
    public RecipientInfo(String userName, String userPhone) {
        this.userName = userName;
        this.userPhone = userPhone;
    }

}
