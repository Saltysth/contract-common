package com.contractreview.common.enums;

import lombok.Getter;

@Getter
public enum TaskStatus {
    PENDING("待处理", "任务已创建，等待执行"),
    RUNNING("执行中", "任务正在执行"),
    COMPLETED("已完成", "任务执行成功完成"),
    FAILED("执行失败", "任务执行失败"),
    CANCELLED("已取消", "任务被用户取消"),
    TIMEOUT("执行超时", "任务执行超时");
    
    private final String displayName;
    private final String description;
    
    TaskStatus(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
}