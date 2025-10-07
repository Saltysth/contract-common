package com.contractreview.common.enums;

import lombok.Getter;

@Getter
public enum TemplateType {
    RISK_ANALYSIS("风险分析", "用于风险分析的提示词模板"),
    COMPLIANCE_CHECK("合规检查", "用于合规检查的提示词模板"),
    CLAUSE_EXTRACTION("条款提取", "用于条款提取的提示词模板"),
    SUMMARY_GENERATION("摘要生成", "用于生成合同摘要的模板"),
    CUSTOM_TEMPLATE("自定义模板", "用户自定义的提示词模板");
    
    private final String displayName;
    private final String description;
    
    TemplateType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
}