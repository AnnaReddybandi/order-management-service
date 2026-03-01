package com.example.order_service.service;

import com.example.order_service.entity.Order;
import com.example.order_service.feign.ProductClient;
import com.example.order_service.feign.UserClient;
import com.example.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepository,
                        UserClient userClient,
                        ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
        this.productClient = productClient;
    }

    @Transactional
    public Order createOrder(Order order) {

        // Reactified: don’t crash backend if Feign fails
        Object user = null;
        Object product = null;

        try {
            user = userClient.getUserById(order.getUserId());
        } catch (Exception e) {
            System.out.println("Warning: Unable to fetch user. Proceeding with order.");
        }

        try {
            product = productClient.getProductById(order.getProductId());
        } catch (Exception e) {
            System.out.println("Warning: Unable to fetch product. Proceeding with order.");
        }

        if (user == null) {
            throw new RuntimeException("User not found or service unavailable with ID: " + order.getUserId());
        }

        if (product == null) {
            throw new RuntimeException("Product not found or service unavailable with ID: " + order.getProductId());
        }

        return orderRepository.save(order);
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
}