package com.example.a2.patterns.chain;

import com.example.a2.model.Order;

public class AmountValidator extends Validator {
    @Override
    protected void doCheck(Order order) {
        if (order.getAmount() == null || order.getAmount() <= 0) {
            throw new IllegalArgumentException("amount must be > 0");
        }
    }
}
