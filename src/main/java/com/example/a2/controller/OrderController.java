package com.example.a2.controller;

import com.example.a2.model.Order;
import com.example.a2.patterns.command.CancelOrderCmd;
import com.example.a2.patterns.command.PlaceOrderCmd;
import com.example.a2.repo.OrderRepo;
import com.example.a2.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;
    private final OrderRepo repo;

    @PostMapping
    public Order create(@RequestBody Order order) {
        // COMMAND pattern: wrap the action in an object
        return new PlaceOrderCmd(service, order).run();
    }

    @PostMapping("/{id}/cancel")
    public Order cancel(@PathVariable Long id) {
        // COMMAND pattern: wrap cancel action in an object
        return new CancelOrderCmd(service, id).run();
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping
    public List<Order> all() {
        return repo.findAll();
    }
}
