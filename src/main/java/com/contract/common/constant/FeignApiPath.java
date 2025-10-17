package com.contract.common.constant;

import lombok.experimental.UtilityClass;

/**
 * Feign API路径常量
 * 统一管理Feign接口的路径定义
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@UtilityClass
public final class FeignApiPath {

    /**
     * 合同管理Feign接口基础路径
     */
    public static final String CONTRACT_BASE_PATH = "/contract-management/feign/v1/contracts";

    /**
     * 合同详情查询路径
     */
    public static final String CONTRACT_DETAIL_PATH = "/{id}";
    public static final String CONTRACT_DELETE_PATH = "/{id}";
    public static final String CONTRACT_CREATE_PATH = "/{uuid}";
    public static final String CONTRACT_UPDATE_PATH = "/{id}";

    /**
     * 合同列表查询路径
     */
    public static final String CONTRACT_SEARCH_PATH = "/search";

}