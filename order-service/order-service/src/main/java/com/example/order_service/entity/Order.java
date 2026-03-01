package com.example.order_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;      // reference ID only

    @Column(nullable = false)
    private Long productId;   // reference ID only

    @Column(nullable = false)
    private Integer quantity;
}