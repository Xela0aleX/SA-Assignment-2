package com.example.a2.patterns.observer;

import com.example.a2.model.Order;

public interface Observer {
    void update(Order order, String message);
}
