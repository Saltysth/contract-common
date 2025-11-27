package com.contract.common.feign;

import com.contract.common.constant.FeignApiPath;
import com.contract.common.constant.FeignServiceName;
import com.contract.common.feign.dto.TriggerClauseExtractionFeignDTO;
import com.contract.common.feign.fallback.ClauseExtractionFeignClientFallback;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 条款抽取管理Feign客户端
 * 提供给其他微服务调用的条款抽取接口
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@FeignClient(
    name = FeignServiceName.CONTRACT_MANAGEMENT_SERVICE,
    contextId = "ClauseExtractionFeignClient",
    path = FeignApiPath.CLAUSE_EXTRACTION_BASE_PATH,
    fallback = ClauseExtractionFeignClientFallback.class
)
public interface ClauseExtractionFeignClient {

    /**
     * 触发条款抽取任务
     * 按照业务逻辑：1. 检查是否存在未删除的抽取任务 2. 返回最新的任务ID或创建新任务
     *
     * @param contractId 合同ID
     * @return 触发结果
     */
    @PostMapping(FeignApiPath.CLAUSE_EXTRACTION_TRIGGER_PATH)
    TriggerClauseExtractionFeignDTO triggerClauseExtraction(
        @PathVariable("contractId") @NotNull @Positive Long contractId);
}