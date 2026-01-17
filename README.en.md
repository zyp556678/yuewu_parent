# Gmall High-Performance Microservices E-Commerce Platform

Gmall is a large-scale distributed e-commerce system built on the **Spring Cloud (Nacos)** microservices architecture. The system encompasses core e-commerce functionalities including product management, shopping cart, order processing, payment, search, and full-text indexing, with performance optimizations specifically designed for high-concurrency scenarios (e.g., flash sales, shopping cart).

## Technology Stack

- **Core Frameworks**: Spring Boot 2.x, Spring Cloud (Nacos)
- **Database**: MySQL 8.0, MyBatis-Plus
- **Caching**: Redis (Redisson distributed locks)
- **Message Queue**: RabbitMQ (delayed queue for order cancellation)
- **Search Engine**: Elasticsearch 7.x
- **Authentication**: JWT + Spring Cloud Gateway
- **API Documentation**: Swagger 2.0

## Project Structure

```
gmall
├── common                      # Common module
│   ├── common-util             # Utility classes (MD5, HttpClient, Result, etc.)
│   ├── rabbit-util             # RabbitMQ configuration and utilities
│   ├── service-util            # Service-layer common configurations (Redis, MyBatis, caching aspects)
│   └── web-util                # Web-layer interceptors
├── model                       # Entity classes and enums (database models)
├── service-client              # Feign remote call clients
│   ├── service-cart-client
│   ├── service-item-client
│   ├── service-list-client
│   ├── service-order-client
│   ├── service-product-client
│   └── service-user-client
├── service                     # Core business microservices
│   ├── service-cart            # Shopping cart service (asynchronous operations, cached cart)
│   ├── service-item            # Product detail page service (static page generation / asynchronous aggregation)
│   ├── service-list            # Search service (Elasticsearch index maintenance and querying)
│   ├── service-mq              # Message queue testing and configuration module
│   ├── service-order           # Order service (place order, payment, MQ-based order cancellation)
│   ├── service-payment         # Payment service (Alipay integration)
│   ├── service-product         # Backend product management service (SKU/SPU)
│   └── service-user            # User service (login, registration, address management)
├── server-gateway              # API Gateway (global filtering, authentication)
└── ware-manage                 # Warehouse management system (independent service)
```

## Core Module Descriptions

### 1. Product Service (service-product)
Provides comprehensive product data management capabilities.
- **SKU/SPU Management**: Supports flexible configuration of product specifications and attributes.
- **Category Management**: Three-level product category hierarchy.
- **Brand Management**: Maintenance of trademark and brand information.
- **Caching Mechanism**: Uses `@GmallCache` annotation for efficient caching (e.g., `getSkuInfo`, `getBaseCategoryList`).

### 2. Shopping Cart Service (service-cart)
Handles user shopping cart logic with optimizations for high concurrency.
- **Data Synchronization**: Merges cart data between logged-in and guest states.
- **Asynchronous Writes**: Uses `@Async` to decouple database operations, improving response speed.
- **Caching Strategy**: Stores cart data in Redis for fast read/write access.

### 3. Search Service (service-list)
Implements full-text product search using Elasticsearch.
- **Index Synchronization**: Automatically syncs index data when products are listed or delisted.
- **Complex Queries**: Supports multi-dimensional search by category, brand, attributes, price range, and keywords.
- **Sorting and Pagination**: Supports comprehensive sorting, new arrival sorting, and price-based sorting.

### 4. Order Service (service-order)
Manages the complete order lifecycle.
- **Order Placement Flow**: Includes inventory validation, transaction token anti-replay, and order creation.
- **Delayed Cancellation**: Uses RabbitMQ delayed queues to automatically cancel unpaid orders after timeout.
- **Order State Transition**: Strict state machine control (e.g., pending payment, paid, shipped, completed).

### 5. Payment Service (service-payment)
Integrates Alipay payment functionality.
- **Unified Order Creation**: Calls Alipay API to generate payment QR codes.
- **Asynchronous Notifications**: Handles asynchronous callbacks from Alipay upon successful payment.
- **Idempotency**: Ensures idempotent processing of payment callbacks.

### 6. Gateway Service (server-gateway)
Serves as the unified entry point for the system.
- **Request Routing**: Routes requests to corresponding microservices.
- **Global Authentication**: `AuthGlobalFilter` intercepts and validates JWT tokens.
- **CORS Configuration**: Resolves cross-origin issues in frontend-backend separation.

## Environment Requirements

- JDK 1.8+
- Maven 3.x
- MySQL 8.0
- Redis 6.x+
- RabbitMQ 3.8.x+
- Elasticsearch 7.x
- Nacos (as configuration center and service discovery)

## Quick Start

1. **Initialize Database**: Execute database scripts to create `gmall` tables.
2. **Configure Nacos**: Import each module’s `application.yml` or `application-dev.yml` into Nacos, or keep local configurations (ensure correct database, Redis, and MQ connections).
3. **Build Project**:
   ```bash
   mvn clean install -DskipTests
   ```
4. **Startup Order**:
   - Nacos
   - Redis
   - RabbitMQ
   - `server-gateway` (gateway)
   - `service-product` (core data)
   - `service-cart`, `service-list`, `service-order`, `service-payment` (business modules)

## License

This project is for learning and research purposes only.