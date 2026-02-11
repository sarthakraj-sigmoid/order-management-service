package com.example.order_management_service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class OrderDTO {

    private Long id;

    @NotBlank
    private String productName;

    @Min(1)
    private Integer quantity;

    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal price;

    private String status;

    private Long customerId;

    public OrderDTO() {
    }

    public OrderDTO(String productName, Integer quantity, BigDecimal price, String status, Long customerId) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
        this.customerId = customerId;
    }

    public OrderDTO(Long id, String productName, Integer quantity, BigDecimal price, String status, Long customerId) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
        this.customerId = customerId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}

