package com.example.a2.patterns.chain;

import com.example.a2.model.Order;

public abstract class Validator {

    private Validator next;

    public Validator link(Validator next) {
        this.next = next;
        return next;
    }

    public void check(Order order) {
        doCheck(order);
        if (next != null) next.check(order);
    }

    protected abstract void doCheck(Order order);
}
