## Cursor Prompts for This Project

### 1. Entity Layer

> Create two JPA Entities in package com.example.order_management_service.entity:
>
> Customer with fields: id (Long, PK), name (String), email (String).
>
> Order with fields: id (Long, PK), productName (String), quantity (Integer), price (BigDecimal), status (Enum: CREATED, PROCESSING, COMPLETED, CANCELLED).
>
> Establish a @ManyToOne relationship from Order to Customer (Lazy fetch).
>
> Add all standard getters, setters, and constructors.

### 2. Repository Layer

> Create Repository interfaces in package com.example.order_management_service.repository for both Customer and Order entities. They should extend JpaRepository.

### 3. DTO Layer

> Create DTO classes in com.example.order_management_service.dto:
>
> CustomerDTO (name, email).
>
> OrderDTO (productName, quantity, price, status, customerId).
>
> Add Jakarta Validation constraints:
>
> Email must be valid.
>
> Quantity must be min 1.
>
> Price must be positive.
>
> Product name cannot be blank.

### 4. Service Layer

> Create OrderService in com.example.order_management_service.service. Implement these methods:
>
> createOrder(OrderDTO dto): Find customer by ID, throw exception if not found. Save order.
>
> getOrderById(Long id): Throw exception if not found.
>
> getAllOrders(): Return list of OrderDTO.
>
> updateStatus(Long id, String status): Update order status.
>
> deleteOrder(Long id).
>
> Also create a simple CustomerService to create and read customers.

### 5. Controller Layer

> Create REST Controllers in com.example.order_management_service.controller:
> 
> CustomerController: POST /customers, GET /customers, GET /customers/{id}.
>
> OrderController: POST /orders, GET /orders, GET /orders/{id}, PUT /orders/{id}/status, DELETE /orders/{id}. Use constructor injection for services. Apply @Valid on request bodies.


## Manual Change

> Validation & Enums: Added handling for 'IllegalArgumentException' to catch invalid Enum inputs (like "POTATO") and return a 400 Bad Request with a user-friendly message.

