package com.contractreview.common.entity;

import com.contractreview.common.enums.ReviewType;
import com.contractreview.common.enums.TaskStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode
public class TaskReference {
    private Long taskId;
    private String taskName;
    private TaskStatus taskStatus;
    private ReviewType reviewType;
    private Long contractId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // 用于合同管理模块引用任务信息，不包含具体执行逻辑
}