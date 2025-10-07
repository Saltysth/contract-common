package com.contractreview.common.constants;

public class TaskConstants {
    // 任务相关常量
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_TIMEOUT_SECONDS = 3600;  // 1小时
    public static final int MAX_TASK_NAME_LENGTH = 255;
    
    // 任务优先级
    public static final int PRIORITY_LOW = 1;
    public static final int PRIORITY_NORMAL = 5;
    public static final int PRIORITY_HIGH = 10;
    public static final int PRIORITY_URGENT = 15;
}