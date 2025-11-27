package com.contract.common.feign.fallback;

import com.contract.common.feign.ClauseExtractionFeignClient;
import com.contract.common.feign.dto.TriggerClauseExtractionFeignDTO;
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
    public TriggerClauseExtractionFeignDTO triggerClauseExtraction(Long contractId) {
        log.error("触发条款抽取失败，服务降级处理: contractId={}", contractId);

        TriggerClauseExtractionFeignDTO fallbackResponse = new TriggerClauseExtractionFeignDTO();
        fallbackResponse.setContractId(contractId);
        fallbackResponse.setExtractionId(null);
        fallbackResponse.setAttachmentUuid(null);
        fallbackResponse.setExtractionStatus("SERVICE_UNAVAILABLE");
        fallbackResponse.setIsNewTask(false);
        fallbackResponse.setMessage("条款抽取服务暂时不可用，请稍后重试");
        fallbackResponse.setCreatedTime(LocalDateTime.now());

        return fallbackResponse;
    }
}