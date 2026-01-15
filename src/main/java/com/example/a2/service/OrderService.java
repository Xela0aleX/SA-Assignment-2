package com.example.a2.service;

import com.example.a2.model.Order;
import com.example.a2.model.OrderStatus;
import com.example.a2.repo.OrderRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo repo;

    public Order saveNewOrder(Order order) {
        // Chain of Responsibility: build and run chain
        com.example.a2.patterns.chain.Validator chain = new com.example.a2.patterns.chain.AmountValidator();
        chain.link(new com.example.a2.patterns.chain.PaymentValidator());
        chain.check(order);

        // Strategy: choose payment behavior at runtime
        com.example.a2.patterns.strategy.PaymentStrategy strategy = switch (order.getPayment()) {
            case CARD -> new com.example.a2.patterns.strategy.CardPay();
            case PAYPAL -> new com.example.a2.patterns.strategy.PaypalPay();
            case COD -> new com.example.a2.patterns.strategy.CodPay();
        };
        strategy.pay(order);

        order.setStatus(OrderStatus.NEW);
        Order saved = repo.save(order);
        log.info("Saved order with id={}, status={}", saved.getId(), saved.getStatus());

        notifyStatusChange(saved, "Order created. Status=" + saved.getStatus());

        return saved;

    }

    public Order findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    private void notifyStatusChange(Order order, String message) {
        com.example.a2.patterns.observer.Subject subject = new com.example.a2.patterns.observer.Subject();
        subject.add(new com.example.a2.patterns.observer.EmailObs());
        subject.add(new com.example.a2.patterns.observer.SmsObs());
        subject.notifyAll(order, message);
    }

    public Order cancel(Long id) {
        Order order = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));

        order.setStatus(com.example.a2.model.OrderStatus.CANCELLED);
        Order saved = repo.save(order);

        notifyStatusChange(saved, "Order cancelled. Status=" + saved.getStatus());
        return saved;
    }

}
