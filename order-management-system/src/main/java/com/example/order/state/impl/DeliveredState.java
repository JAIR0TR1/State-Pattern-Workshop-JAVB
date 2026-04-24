package com.example.order.state.impl;

import com.example.order.model.Order;
import com.example.order.state.OrderState;

public class DeliveredState implements OrderState {
    @Override
    public void pay(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public String getStatusName() {
        return "DELIVERED";
    }
}
