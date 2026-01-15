package com.example.a2.patterns.observer;

import com.example.a2.model.Order;

import java.util.ArrayList;
import java.util.List;

public class Subject {

    private final List<Observer> observers = new ArrayList<>();

    public void add(Observer o) {
        observers.add(o);
    }

    public void notifyAll(Order order, String message) {
        for (Observer o : observers) {
            o.update(order, message);
        }
    }
}
