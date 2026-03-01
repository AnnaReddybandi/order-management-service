package com.example.order_service.feign;

import org.springframework.stereotype.Component;

@Component
public class ProductClientFallback implements ProductClient {
    @Override
    public Object getProductById(Long id) {
        // Return null or default response if product-service is down
        System.out.println("Product service unavailable for id: " + id);
        return null;
    }
}