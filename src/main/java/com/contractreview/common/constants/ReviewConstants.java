package com.contractreview.common.constants;

import com.contractreview.common.enums.ReviewType;
import com.contractreview.common.enums.RuleType;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ReviewConstants {
    // 审查相关常量
    public static final int MAX_RULE_NAME_LENGTH = 255;
    public static final int MAX_TEMPLATE_NAME_LENGTH = 255;
    public static final int MAX_RULE_CONTENT_SIZE = 50000;  // 50KB
    public static final int MAX_TEMPLATE_CONTENT_SIZE = 100000;  // 100KB
    
    // 审查类型默认配置
    public static final Map<ReviewType, List<RuleType>> DEFAULT_RULE_MAPPING = Map.of(
        ReviewType.FULL_REVIEW, Arrays.asList(RuleType.RISK_DETECTION, RuleType.COMPLIANCE_CHECK, RuleType.CLAUSE_EXTRACTION),
        ReviewType.PARTIAL_REVIEW, Arrays.asList(RuleType.RISK_DETECTION),
        ReviewType.CUSTOM_REVIEW, Arrays.asList(RuleType.COMPLIANCE_CHECK)
    );
}