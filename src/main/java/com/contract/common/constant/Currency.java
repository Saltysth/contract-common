package com.contract.common.constant;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 货币类型枚举
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum Currency {
    /**
     * 人民币
     */
    CNY("人民币", "¥", "156"),
    
    /**
     * 美元
     */
    USD("美元", "$", "840"),
    
    /**
     * 欧元
     */
    EUR("欧元", "€", "978"),
    
    /**
     * 英镑
     */
    GBP("英镑", "£", "826"),
    
    /**
     * 日元
     */
    JPY("日元", "¥", "392"),
    
    /**
     * 港币
     */
    HKD("港币", "HK$", "344");
    
    private final String name;
    private final String symbol;
    private final String code;
    
}