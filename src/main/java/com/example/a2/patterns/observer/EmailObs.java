package com.example.a2.patterns.observer;

import com.example.a2.model.Order;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class EmailObs implements Observer {
    @Override
    public void update(Order order, String message) {
        log.info("OBSERVER: EMAIL to {} -> {}", order.getEmail(), message);
    }
}
