# Contract Common

合同审查平台共享基础库，为微服务架构提供统一的 Feign 客户端接口、DTO 对象和工具类。

## 开源协议

本项目采用 [MIT License](LICENSE) 开源协议。

## 技术介绍

本模块基于 Spring Cloud 构建，主要功能包括：

- **Feign 客户端**：合同、条款、提示词、审查规则等服务的统一调用接口
- **DTO 对象**：跨服务通信的数据传输对象，支持分页查询
- **业务枚举**：合同类型、审查类型、提取状态等业务常量
- **工具类**：日期处理、Token 转发等通用工具
- **Feign 配置**：支持服务间调用时的 Token 自动转发

## 快速开始

### Maven 依赖

```xml
<dependency>
    <groupId>com.saltyfish</groupId>
    <artifactId>contract-common</artifactId>
    <version>0.0.1</version>
</dependency>
```

### 启用 Feign 客户端

在启动类上添加 `@EnableFeignClients` 注解：

```java
@SpringBootApplication
@EnableFeignClients(basePackages = "com.contract.common.feign")
public class YourApplication {
    public static void main(String[] args) {
        SpringApplication.run(YourApplication.class, args);
    }
}
```

### 使用示例

```java
@Service
@RequiredArgsConstructor
public class YourService {
    private final ContractFeignClient contractFeignClient;

    public ContractFeignDTO getContract(Long id) {
        return contractFeignClient.getById(id);
    }
}
```
