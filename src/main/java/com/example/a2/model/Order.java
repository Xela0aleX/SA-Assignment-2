package com.example.a2.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String phone;
    private Double amount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod payment;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
