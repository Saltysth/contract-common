package com.contractreview.common.util;

import com.contractreview.common.constants.ReviewConstants;

public class ValidationUtils {
    
    public static boolean isValidRuleName(String ruleName) {
        return ruleName != null && 
               ruleName.trim().length() > 0 && 
               ruleName.length() <= ReviewConstants.MAX_RULE_NAME_LENGTH;
    }
    
    public static boolean isValidRuleContent(String ruleContent) {
        return ruleContent != null && 
               ruleContent.length() <= ReviewConstants.MAX_RULE_CONTENT_SIZE;
    }
    
    public static boolean isValidTemplateName(String templateName) {
        return templateName != null && 
               templateName.trim().length() > 0 && 
               templateName.length() <= ReviewConstants.MAX_TEMPLATE_NAME_LENGTH;
    }
    
    public static boolean isValidTemplateContent(String templateContent) {
        return templateContent != null && 
               templateContent.length() <= ReviewConstants.MAX_TEMPLATE_CONTENT_SIZE;
    }
    
    private ValidationUtils() {
        // 私有构造函数，防止实例化
    }
}