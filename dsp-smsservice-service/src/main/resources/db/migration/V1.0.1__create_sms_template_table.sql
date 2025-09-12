-- 创建短信模板表
CREATE TABLE IF NOT EXISTS sms_template (
    template_id VARCHAR(36) PRIMARY KEY COMMENT '模板ID',
    template_text TEXT NOT NULL COMMENT '模板内容',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '短信模板表';

-- 插入默认模板数据
INSERT INTO sms_template (template_id, template_text) VALUES 
-- 待办提醒类模板
('1', '【待办提醒】您有一个新的待办事项需要处理：${businessName}，请及时登录系统处理。'),
('2', '【待办提醒】您有一个待审核的申请，申请编号：${businessPrimaryKey}，请尽快处理。'),
('3', '【待办提醒】您有一个待处理的工单，工单编号：${businessPrimaryKey}，请及时处理。'),

-- 流程相关者通知类模板
('4', '【流程通知】您的申请已提交审核，申请编号：${businessPrimaryKey}，请等待审核结果。'),
('5', '【流程通知】您的申请已审核通过，申请编号：${businessPrimaryKey}，请及时查看。'),
('6', '【流程通知】您的申请被驳回，申请编号：${businessPrimaryKey}，驳回原因：${rejectReason}，请修改后重新提交。'),
('7', '【流程通知】您的申请已进入${currentStep}环节，申请编号：${businessPrimaryKey}，请关注处理进度。'),

-- 督导提醒类模板
('8', '【督导提醒】您负责的${businessName}已超过${duration}天未处理，请及时处理。'),
('9', '【督导提醒】您负责的${businessName}即将到期，请尽快处理。'),
('10', '【督导提醒】您负责的${businessName}已逾期${duration}天，请立即处理。'),

-- 合并类模板
('11', '【合并通知】您有${count}个待办事项需要处理，请及时登录系统查看。'),
('12', '【合并通知】您有${count}个申请待审核，请及时处理。'),
('13', '【合并通知】您有${count}个工单待处理，请及时处理。'),

-- 系统通知类模板
('14', '【系统通知】您的账号${accountId}已成功登录系统，如非本人操作，请及时修改密码。'),
('15', '【系统通知】您的密码已修改成功，如非本人操作，请立即联系管理员。'),
('16', '【系统通知】系统将于${maintenanceTime}进行维护，请提前做好相关工作安排。'); 