

# 悦物在线商城系统 (Gmall) 高性能微服务电商平台

悦物在线商城系统是一个基于 **Spring Cloud (Nacos)** 微服务架构的大型分布式电商系统。系统涵盖了商品管理、购物车、订单处理、支付、搜索、全文检索等核心电商功能模块，并针对高并发场景（秒杀、购物车）进行了性能优化。

## 技术栈

- **核心框架**: Spring Boot 2.x, Spring Cloud (Nacos)
- **数据库**: MySQL 8.0, MyBatis-Plus
- **缓存**: Redis (Redisson分布式锁)
- **消息队列**: RabbitMQ (延迟队列处理订单取消)
- **搜索引擎**: Elasticsearch 7.x
- **权限认证**: JWT + Spring Cloud Gateway
- **接口文档**: Swagger 2.0

## 项目结构

```
gmall
├── common                      # 公共模块
│   ├── common-util             # 工具类 (MD5, HttpClient, Result等)
│   ├── rabbit-util             # RabbitMQ 配置与工具
│   ├── service-util            # 服务层公共配置 (Redis, MyBatis, 缓存切面)
│   └── web-util                # Web层拦截器
├── model                       # 实体类与枚举 (数据库模型)
├── service-client              # Feign 远程调用客户端
│   ├── service-cart-client
│   ├── service-item-client
│   ├── service-list-client
│   ├── service-order-client
│   ├── service-product-client
│   └── service-user-client
├── service                     # 核心业务微服务
│   ├── service-cart            # 购物车服务 (异步化操作, 缓存购物车)
│   ├── service-item            # 商品详情页服务 (页面静态化/异步聚合)
│   ├── service-list            # 搜索服务 (Elasticsearch索引维护与查询)
│   ├── service-mq              # 消息队列测试与配置模块
│   ├── service-order           # 订单服务 (下单, 支付, MQ取消订单)
│   ├── service-payment         # 支付服务 (对接支付宝)
│   ├── service-product         # 后台商品管理服务 (SKU/SPU)
│   └── service-user            # 用户服务 (登录, 注册, 地址管理)
├── server-gateway              # API 网关 (全局过滤, 鉴权)
└── ware-manage                 # 仓储管理系统 (独立服务)
```

## 核心模块介绍

### 1. 商品服务 (service-product)
提供完整的商品数据管理能力。
- **SKU/SPU管理**: 支持商品规格、属性的灵活配置。
- **分类管理**: 三级商品分类体系。
- **品牌管理**: 商标与品牌信息维护。
- **缓存机制**: 使用 `@GmallCache` 注解实现高效缓存 (如 `getSkuInfo`, `getBaseCategoryList`)。

### 2. 购物车服务 (service-cart)
处理用户购物车逻辑，针对高并发进行了优化。
- **数据同步**: 登录/未登录状态下的购物车数据合并。
- **异步写入**: 使用 `@Async` 将数据库操作异步化，提高响应速度。
- **缓存策略**: Redis 存储购物车数据，支持快速读写。

### 3. 搜索服务 (service-list)
基于 Elasticsearch 实现商品全文检索。
- **索引同步**: 商品上下架时自动同步索引数据。
- **复杂检索**: 支持分类、品牌、属性、价格区间、关键字等多维度搜索。
- **排序与分页**: 支持综合排序、新品排序、价格排序。

### 4. 订单服务 (service-order)
管理订单全生命周期。
- **下单流程**: 库存校验、交易令牌防重、订单创建。
- **延时取消**: 利用 RabbitMQ 延迟队列实现超时未支付自动取消订单。
- **订单状态流转**: 严格的状态机控制 (待支付、已支付、已发货、已完成等)。

### 5. 支付服务 (service-payment)
集成支付宝支付。
- **统一下单**: 调用支付宝 API 生成支付二维码。
- **异步通知**: 处理支付宝支付成功后的异步回调。
- **幂等性**: 确保支付回调的幂等性处理。

### 6. 网关服务 (server-gateway)
作为系统的统一入口。
- **路由分发**: 将请求路由到对应的微服务。
- **全局鉴权**: `AuthGlobaFilter` 拦截并校验 Token。
- **跨域配置**: 解决前后端分离的跨域问题。

## 环境要求

- JDK 1.8+
- Maven 3.x
- MySQL 8.0
- Redis 6.x+
- RabbitMQ 3.8.x+
- Elasticsearch 7.x
- Nacos (作为配置中心与服务发现)

## 快速启动

1. **初始化数据库**: 执行数据库脚本创建 `gmall` 相关库表。
2. **配置 Nacos**: 将各模块的 `application.yml` 或 `application-dev.yml` 配置导入 Nacos 或保持本地配置（确保数据库、Redis、MQ 连接正确）。
3. **构建项目**:
   ```bash
   mvn clean install -DskipTests
   ```
4. **启动顺序**:
   - Nacos
   - Redis
   - RabbitMQ
   - `server-gateway` (网关)
   - `service-product` (基础数据)
   - `service-cart`, `service-list`, `service-order`, `service-payment` (业务模块)

## License

本项目仅供学习研究使用。