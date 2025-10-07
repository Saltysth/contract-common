package com.contractreview.common.exception;

public class TaskException extends ContractException {
    public static final String TASK_NOT_FOUND = "TASK_NOT_FOUND";
    public static final String TASK_EXECUTION_FAILED = "TASK_EXECUTION_FAILED";
    public static final String TASK_TIMEOUT = "TASK_TIMEOUT";
    
    public TaskException(String errorCode, String message) {
        super(errorCode, message);
    }
    
    public static TaskException taskNotFound(Long taskId) {
        return new TaskException(TASK_NOT_FOUND, "任务不存在: " + taskId);
    }
    
    public static TaskException executionFailed(String reason) {
        return new TaskException(TASK_EXECUTION_FAILED, "任务执行失败: " + reason);
    }
    
    public static TaskException timeout(Long taskId) {
        return new TaskException(TASK_TIMEOUT, "任务执行超时: " + taskId);
    }
}