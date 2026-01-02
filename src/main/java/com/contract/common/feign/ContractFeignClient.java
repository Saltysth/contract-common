package com.contract.common.feign;


import com.contract.common.constant.FeignApiPath;
import com.contract.common.constant.FeignServiceName;
import com.contract.common.feign.dto.ContractFeignDTO;
import com.contract.common.feign.dto.ContractPageResultFeignDTO;
import com.contract.common.feign.dto.ContractQueryFeignDTO;
import com.contract.common.feign.dto.UpdateContractFeignRequest;
import com.contract.common.feign.fallback.ContractFeignClientFallback;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * 合同管理Feign客户端
 * 提供给其他微服务调用的合同查询接口
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@FeignClient(
    name = FeignServiceName.CONTRACT_MANAGEMENT_SERVICE,
    contextId = "ContractFeignClient",
    path = FeignApiPath.CONTRACT_BASE_PATH,
    fallback = ContractFeignClientFallback.class
)
public interface ContractFeignClient {
    /**
     * 创建合同
     *
     * @param uuid 文件UUID
     * @return 创建结果
     */
    @PostMapping(FeignApiPath.CONTRACT_CREATE_PATH)
    ContractFeignDTO createContract(@PathVariable("uuid") String uuid);


    /**
     * 更新合同信息
     *
     * @param id      合同ID
     * @param request 更新请求
     * @return 更新后的合同信息
     */
    @PutMapping(FeignApiPath.CONTRACT_UPDATE_PATH)
    ContractFeignDTO updateContract(
        @PathVariable("id") @NotNull @Positive Long id,
        @Valid @RequestBody UpdateContractFeignRequest request);

    /**
     * 根据ID查询合同详情
     *
     * @param id 合同ID
     * @return 合同详情DTO，如果不存在返回null
     */
    @GetMapping(FeignApiPath.CONTRACT_DETAIL_PATH)
    ContractFeignDTO getContractById(@PathVariable("id") Long id);

    @GetMapping(FeignApiPath.CONTRACT_DETAIL_PATH)
    ContractFeignDTO getContractById(@PathVariable("id") Long id, @RequestHeader(name = "X-Internal-Auth-Secret", required = false) String authHeader);

    /**
     * 根据条件查询合同列表
     *
     * @param queryDTO 查询条件
     * @return 分页查询结果
     */
    @PostMapping(FeignApiPath.CONTRACT_SEARCH_PATH)
    ContractPageResultFeignDTO searchContracts(@RequestBody ContractQueryFeignDTO queryDTO);

    /**
     * 删除合同
     *
     * @param id 合同ID
     * @return 删除结果
     */
    @DeleteMapping(FeignApiPath.CONTRACT_DELETE_PATH)
    Boolean deleteContract(@PathVariable("id") @NotNull @Positive Long id);
}