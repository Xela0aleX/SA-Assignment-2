package com.example.a2.patterns.observer;

import com.example.a2.model.Order;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SmsObs implements Observer {
    @Override
    public void update(Order order, String message) {
        if (order.getPhone() == null || order.getPhone().isBlank()) {
            log.info("OBSERVER: SMS skipped (no phone). msg={}", message);
            return;
        }
        log.info("OBSERVER: SMS to {} -> {}", order.getPhone(), message);
    }
}
