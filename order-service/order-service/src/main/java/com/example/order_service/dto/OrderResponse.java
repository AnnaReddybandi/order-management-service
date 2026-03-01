package com.example.order_service.dto;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private Long orderId;
    private Integer quantity;

    private Long userId;
    private String userName;
    private String userEmail;

    private Long productId;
    private String productName;
    private Double productPrice;
}