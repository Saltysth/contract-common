package com.contractreview.common.exception;

public class ReviewRuleException extends ContractException {
    public static final String RULE_NOT_FOUND = "RULE_NOT_FOUND";
    public static final String INVALID_RULE_CONTENT = "INVALID_RULE_CONTENT";
    public static final String RULE_NAME_DUPLICATE = "RULE_NAME_DUPLICATE";
    
    public ReviewRuleException(String errorCode, String message) {
        super(errorCode, message);
    }
    
    public static ReviewRuleException ruleNotFound(Long ruleId) {
        return new ReviewRuleException(RULE_NOT_FOUND, "审查规则不存在: " + ruleId);
    }
    
    public static ReviewRuleException invalidRuleContent(String reason) {
        return new ReviewRuleException(INVALID_RULE_CONTENT, "无效的规则内容: " + reason);
    }
}