package com.example.techzone.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String userName;
    private Long productId;
    private String productName;

    private int quantity;
    private String address;
    private String pincode;

    private LocalDateTime orderTime = LocalDateTime.now();
}
