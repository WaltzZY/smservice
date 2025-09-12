package com.inspur.dsp.direct.entity.vo;


import lombok.Data;

@Data
public class Supervision {
    private String userName;

    private String userPhone;

    private String AssociatedBusinessIdentifier;
    private String BusinessCode;
    private String ReminderCategory;
    public Supervision(String userName, String userPhone,  String associatedBusinessIdentifier, String businessCode, String reminderCategory) {
        this.userName = userName;
        this.userPhone = userPhone;
        this.AssociatedBusinessIdentifier = associatedBusinessIdentifier;
        this.BusinessCode = businessCode;
        this.ReminderCategory = reminderCategory;
    }
}
