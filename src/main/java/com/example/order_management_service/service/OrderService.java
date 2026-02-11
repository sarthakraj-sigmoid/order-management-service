package com.example.order_management_service.service;

import com.example.order_management_service.dto.OrderDTO;
import com.example.order_management_service.entity.Customer;
import com.example.order_management_service.entity.Order;
import com.example.order_management_service.exception.ResourceNotFoundException;
import com.example.order_management_service.repository.CustomerRepository;
import com.example.order_management_service.repository.OrderRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    public OrderDTO createOrder(OrderDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + dto.getCustomerId()));

        Order order = new Order(
                dto.getProductName(),
                dto.getQuantity(),
                dto.getPrice(),
                dto.getStatus() != null ? Order.Status.valueOf(dto.getStatus()) : Order.Status.CREATED,
                customer
        );

        Order saved = orderRepository.save(order);
        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return toDto(order);
    }

    @Transactional(readOnly = true)
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public OrderDTO updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        order.setStatus(Order.Status.valueOf(status));
        Order updated = orderRepository.save(order);
        return toDto(updated);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }

    private OrderDTO toDto(Order order) {
        return new OrderDTO(
                order.getId(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice(),
                order.getStatus() != null ? order.getStatus().name() : null,
                order.getCustomer() != null ? order.getCustomer().getId() : null
        );
    }
}

