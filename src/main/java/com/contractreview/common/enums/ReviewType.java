package com.contractreview.common.enums;

import lombok.Getter;

@Getter
public enum ReviewType {
    FULL_REVIEW("全面审查", "审查所有选中条款，适用于重要合同"),
    PARTIAL_REVIEW("部分审查", "仅审查核心风险项目，适用于常规合同"),
    CUSTOM_REVIEW("合规审查", "自定义审查具体的审查项目");
    
    private final String displayName;
    private final String description;
    
    ReviewType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
}