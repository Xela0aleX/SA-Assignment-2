package com.example.a2.patterns.strategy;

import com.example.a2.model.Order;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PaypalPay implements PaymentStrategy {
    @Override
    public void pay(Order order) {
        log.info("STRATEGY: PAYPAL payment processed for amount={}", order.getAmount());
    }
}
