package com.example.order_service.feign;

import org.springframework.stereotype.Component;

@Component
public class UserClientFallback implements UserClient {
    @Override
    public Object getUserById(Long id) {
        // Return null or default response if user-service is down
        System.out.println("User service unavailable for id: " + id);
        return null;
    }
}