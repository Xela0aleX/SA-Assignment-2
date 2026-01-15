package com.example.a2.patterns.command;

import com.example.a2.model.Order;
import com.example.a2.service.OrderService;

public class PlaceOrderCmd implements Command<Order> {

    private final OrderService service;
    private final Order order;

    public PlaceOrderCmd(OrderService service, Order order) {
        this.service = service;
        this.order = order;
    }

    @Override
    public Order run() {
        return service.saveNewOrder(order);
    }
}
