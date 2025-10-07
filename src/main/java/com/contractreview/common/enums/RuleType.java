package com.contractreview.common.enums;

import lombok.Getter;

@Getter
public enum RuleType {
    RISK_DETECTION("风险评估", "检测合同中的风险条款"),
    COMPLIANCE_CHECK("合规检查", "检查合同的合规性"),
    CLAUSE_EXTRACTION("条款提取", "提取特定类型的条款"),
    ENTITY_RECOGNITION("实体识别", "识别合同中的关键实体"),
    CUSTOM_RULE("自定义规则", "用户自定义的审查规则");
    
    private final String displayName;
    private final String description;
    
    RuleType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
}