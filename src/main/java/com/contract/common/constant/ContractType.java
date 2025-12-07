package com.contract.common.constant;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 合同类型枚举
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ContractType {
    /**
     * 销售合同
     */
    SALES("销售合同"),

    /**
     * 采购合同
     */
    PURCHASE("采购合同"),

    /**
     * 服务合同
     */
    SERVICE("服务合同"),

    /**
     * 租赁合同
     */
    LEASE("租赁合同"),

    /**
     * 劳务合同
     */
    LABOR("劳务合同"),

    /**
     * 技术合同
     */
    TECHNICAL("技术合同"),

    /**
     * 其他合同
     */
    OTHER("其他合同"),

    /**
     * 雇佣合同
     */
    EMPLOYMENT("雇佣合同");

    private final String displayName;

    /**
     * 根据显示名称获取对应的合同类型枚举
     *
     * @param displayName 合同类型显示名称
     * @return 匹配的枚举常量，无匹配项则返回null
     */
    public static ContractType of(String displayName) {
        // 空值判断，避免空指针异常
        if (displayName == null) {
            return null;
        }
        // 遍历所有枚举常量，匹配显示名称
        for (ContractType contractType : ContractType.values()) {
            if (displayName.equals(contractType.getDisplayName())) {
                return contractType;
            }
        }
        // 无匹配项返回null
        return null;
    }
}