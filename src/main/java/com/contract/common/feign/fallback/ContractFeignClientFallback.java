package com.contract.common.feign.fallback;

import com.contract.common.feign.ContractFeignClient;
import com.contract.common.feign.dto.ContractFeignDTO;
import com.contract.common.feign.dto.ContractPageResultFeignDTO;
import com.contract.common.feign.dto.ContractQueryFeignDTO;
import com.contract.common.feign.dto.UpdateContractFeignRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * 合同管理Feign客户端降级处理
 * 当合同管理服务不可用时的兜底实现
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Slf4j
@Component
public class ContractFeignClientFallback implements ContractFeignClient {

    @Override
    public ContractFeignDTO createContract(@PathVariable("uuid") String uuid) {
        log.warn("合同管理服务不可用，无法创建合同，合同ID: {}", uuid);
        return null;
    }

    @Override
    public ContractFeignDTO updateContract(@PathVariable("id") Long id,
        @RequestBody UpdateContractFeignRequest request) {
        log.warn("合同管理服务不可用，无法更新合同，合同ID: {}", id);
        return null;
    }

    @Override
    public ContractFeignDTO getContractById(Long id) {
        log.warn("合同管理服务不可用，无法查询合同详情，合同ID: {}", id);
        return null;
    }

    @Override
    public ContractFeignDTO getContractById(Long id, @RequestHeader(name = "X-Internal-Auth-Secret", required = false) String authHeader) {
        log.warn("合同管理服务不可用，无法查询合同详情，合同ID: {}", id);
        return null;
    }

    @Override
    public ContractPageResultFeignDTO searchContracts(ContractQueryFeignDTO queryDTO) {
        log.warn("合同管理服务不可用，无法查询合同列表，查询条件: {}", queryDTO);
        return ContractPageResultFeignDTO.empty();
    }

    @Override
    public Boolean deleteContract(@PathVariable("id") Long id) {
        log.warn("合同管理服务不可用，无法删除合同，合同ID: {}", id);
        return false;
    }
}