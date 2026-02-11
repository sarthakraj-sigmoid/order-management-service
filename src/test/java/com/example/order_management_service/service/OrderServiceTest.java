package com.example.order_management_service.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.order_management_service.dto.OrderDTO;
import com.example.order_management_service.entity.Customer;
import com.example.order_management_service.entity.Order;
import com.example.order_management_service.exception.ResourceNotFoundException;
import com.example.order_management_service.repository.CustomerRepository;
import com.example.order_management_service.repository.OrderRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private OrderService orderService;

    private Customer customer;

    @BeforeEach
    void setUp() {
        customer = new Customer(1L, "John Doe", "john.doe@example.com");
    }

    @Test
    void createOrder_success() {
        OrderDTO dto = new OrderDTO(
                "Product A",
                2,
                new BigDecimal("19.99"),
                "CREATED",
                1L
        );

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        Order savedOrder = new Order(
                1L,
                dto.getProductName(),
                dto.getQuantity(),
                dto.getPrice(),
                Order.Status.CREATED,
                customer
        );

        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        OrderDTO result = orderService.createOrder(dto);

        assertEquals(dto.getProductName(), result.getProductName());
        assertEquals(dto.getQuantity(), result.getQuantity());
        assertEquals(dto.getPrice(), result.getPrice());
        assertEquals(dto.getStatus(), result.getStatus());
        assertEquals(dto.getCustomerId(), result.getCustomerId());

        verify(customerRepository).findById(1L);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void createOrder_customerNotFound_throwsException() {
        OrderDTO dto = new OrderDTO(
                "Product A",
                2,
                new BigDecimal("19.99"),
                "CREATED",
                99L
        );

        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> orderService.createOrder(dto));
        assertEquals("Customer not found with id: 99", ex.getMessage());

        verify(customerRepository).findById(99L);
    }
}

