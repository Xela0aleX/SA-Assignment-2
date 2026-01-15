package com.example.a2.patterns.strategy;

import com.example.a2.model.Order;

public interface PaymentStrategy {
    void pay(Order order);
}
