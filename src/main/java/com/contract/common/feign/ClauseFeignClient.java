package com.contract.common.feign;

import com.contract.common.constant.FeignApiPath;
import com.contract.common.constant.FeignServiceName;
import com.contract.common.feign.dto.ClauseFeignDTO;
import com.contract.common.feign.dto.ClausePageResultFeignDTO;
import com.contract.common.feign.dto.ClauseQueryFeignDTO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * 条款管理Feign客户端
 * 提供给其他微服务调用的条款查询接口
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@FeignClient(
    name = FeignServiceName.CONTRACT_MANAGEMENT_SERVICE,
    contextId = "ClauseFeignClient",
    path = FeignApiPath.CLAUSE_BASE_PATH
)
public interface ClauseFeignClient {

    /**
     * 根据ID获取条款详情
     *
     * @param id 条款ID
     * @return 条款详情，如果不存在返回null
     */
    @GetMapping(FeignApiPath.CLAUSE_DETAIL_PATH)
    ClauseFeignDTO getClauseById(@PathVariable("id") Long id);

    /**
     * 根据抽取任务ID查询条款列表
     *
     * @param extractionTaskId 抽取任务ID
     * @return 条款列表
     */
    @GetMapping(FeignApiPath.CLAUSE_BY_EXTRACTION_TASK_PATH)
    List<ClauseFeignDTO> getClausesByExtractionTaskId(@PathVariable("extractionTaskId") Long extractionTaskId);

    /**
     * 根据合同ID查询条款列表
     *
     * @param contractId 合同ID
     * @return 条款列表
     */
    @GetMapping(FeignApiPath.CLAUSE_BY_CONTRACT_PATH)
    List<ClauseFeignDTO> getClausesByContractId(@PathVariable("contractId") Long contractId, @RequestHeader(name = "X-Internal-Auth-Secret", required = false) String authHeader);

    @GetMapping(FeignApiPath.CLAUSE_BY_CONTRACT_PATH)
    List<ClauseFeignDTO> getClausesByContractId(@PathVariable("contractId") Long contractId);

    /**
     * 根据条件分页查询条款
     *
     * @param queryDTO 查询条件
     * @return 分页查询结果
     */
    @PostMapping(FeignApiPath.CLAUSE_SEARCH_PATH)
    ClausePageResultFeignDTO searchClauses(@RequestBody ClauseQueryFeignDTO queryDTO);
}