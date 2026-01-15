package com.example.a2.patterns.chain;

import com.example.a2.model.Order;

public class PaymentValidator extends Validator {
    @Override
    protected void doCheck(Order order) {
        if (order.getPayment() == null) {
            throw new IllegalArgumentException("payment method is required");
        }
        if (order.getEmail() == null || order.getEmail().isBlank()) {
            throw new IllegalArgumentException("email is required");
        }
    }
}
