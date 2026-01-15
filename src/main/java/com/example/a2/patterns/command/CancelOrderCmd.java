package com.example.a2.patterns.command;

import com.example.a2.model.Order;
import com.example.a2.service.OrderService;

public class CancelOrderCmd implements Command<Order> {

    private final OrderService service;
    private final Long id;

    public CancelOrderCmd(OrderService service, Long id) {
        this.service = service;
        this.id = id;
    }

    @Override
    public Order run() {
        return service.cancel(id);
    }
}
