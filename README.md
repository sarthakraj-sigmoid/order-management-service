## Order Management Service

Simple Spring Boot REST API for managing customers and orders, using JPA and an in-memory H2 database.

### Prerequisites

- Java 17+
- Maven 3.8+

### Running the Application

From the project root:

```bash
./mvnw spring-boot:run
```

By default, the application starts on `http://localhost:8080`. Wait until you see "Started OrderManagementServiceApplication" in the logs.

### Verifying with curl

Use a **separate terminal** from the one running the app. If you get no response or "Connection refused", start the app first with `./mvnw spring-boot:run` and wait until it says "Started OrderManagementServiceApplication".

**Check the app is up** (should return `[]` or a list):

```bash
curl http://localhost:8080/customers
```

**1. Create a customer** (single line — copy and paste as one line):

```bash
curl -X POST http://localhost:8080/customers -H "Content-Type: application/json" -d "{\"name\":\"John Doe\",\"email\":\"john.doe@example.com\"}"
```

You should get JSON with `id`, `name`, and `email`.

**2. Get all customers**

```bash
curl http://localhost:8080/customers
```

**3. Get customer by id** (use the `id` from step 1, e.g. 1)

```bash
curl http://localhost:8080/customers/1
```

**4. Create an order** (use the same customer `id` from step 1 for `customerId`)

```bash
curl -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"productName\":\"Laptop\",\"quantity\":1,\"price\":999.99,\"status\":\"CREATED\",\"customerId\":1}"
```

**5. Get all orders**

```bash
curl http://localhost:8080/orders
```

**6. Get order by id** (use the order `id` from step 4, e.g. 1)

```bash
curl http://localhost:8080/orders/1
```

**7. Update order status**

```bash
curl -X PUT http://localhost:8080/orders/1/status -H "Content-Type: application/json" -d "{\"status\":\"PROCESSING\"}"
```

**8. Delete order**

```bash
curl -X DELETE http://localhost:8080/orders/1
```

**9. Verify 404** (order no longer exists)

```bash
curl -w "\nHTTP status: %{http_code}\n" http://localhost:8080/orders/1
```

**404 – Resource not found**

```bash
# Order not found (use an id that doesn't exist, e.g. 999)
curl -w "\nHTTP status: %{http_code}\n" http://localhost:8080/orders/999

# Customer not found
curl -w "\nHTTP status: %{http_code}\n" http://localhost:8080/customers/999
```

Expected: JSON body with `"message":"Order not found with id: 999"` (or customer equivalent) and **HTTP status: 404**.

**400 – Validation errors**

```bash
# Invalid email
curl -w "\nHTTP status: %{http_code}\n" -X POST http://localhost:8080/customers -H "Content-Type: application/json" -d "{\"name\":\"X\",\"email\":\"not-an-email\"}"

# Order: blank productName, quantity 0, invalid price
curl -w "\nHTTP status: %{http_code}\n" -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"productName\":\"\",\"quantity\":0,\"price\":-1,\"customerId\":1}"
```

Expected: JSON body with `"message":"Validation failed"` and an `"errors"` array listing field errors; **HTTP status: 400**.

#### H2 Console

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

### API Overview

Base URL: `http://localhost:8080`

#### Customers

- **Create customer**
  - **POST** `/customers`
  - Request body:
    ```json
    {
      "name": "John Doe",
      "email": "john.doe@example.com"
    }
    ```

- **Get all customers**
  - **GET** `/customers`

- **Get customer by id**
  - **GET** `/customers/{id}`

#### Orders

- **Create order**
  - **POST** `/orders`
  - Request body:
    ```json
    {
      "productName": "Laptop",
      "quantity": 1,
      "price": 999.99,
      "status": "CREATED",
      "customerId": 1
    }
    ```

- **Get all orders**
  - **GET** `/orders`

- **Get order by id**
  - **GET** `/orders/{id}`

- **Update order status**
  - **PUT** `/orders/{id}/status`
  - Request body:
    ```json
    {
      "status": "PROCESSING"
    }
    ```

- **Delete order**
  - **DELETE** `/orders/{id}`

### Running Tests

From the project root:

```bash
./mvnw test
```

