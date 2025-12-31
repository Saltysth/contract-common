package com.contract.common.feign.fallback;

import com.contract.common.dto.DeleteClauseExtractionResponse;
import com.contract.common.dto.TriggerClauseExtractionResponse;
import com.contract.common.feign.ClauseExtractionFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 条款抽取Feign客户端熔断降级处理
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Slf4j
@Component
public class ClauseExtractionFeignClientFallback implements ClauseExtractionFeignClient {

    @Override
    public TriggerClauseExtractionResponse triggerClauseExtraction(Long contractId) {
        log.error("触发条款抽取失败，服务降级处理: contractId={}", contractId);

        return TriggerClauseExtractionResponse.error(contractId, "条款抽取服务暂时不可用，请稍后重试");
    }

    @Override
    public TriggerClauseExtractionResponse triggerClauseExtraction(Long contractId, String authHeader) {
        log.error("触发条款抽取失败，服务降级处理: contractId={}", contractId);

        return TriggerClauseExtractionResponse.error(contractId, "条款抽取服务暂时不可用，请稍后重试");
    }

    @Override
    public DeleteClauseExtractionResponse deleteClauseExtraction(Long contractId) {
        log.error("删除条款抽取失败，服务降级处理: contractId={}", contractId);

        return DeleteClauseExtractionResponse.error(contractId, "条款抽取服务暂时不可用，请稍后重试");
    }
}