package com.example.order.state.impl;

import com.example.order.model.Order;
import com.example.order.state.OrderState;

public class PaidState implements OrderState {
    @Override
    public void pay(Order order) {
        throw new IllegalStateException("Order is already paid.");
    }

    @Override
    public void ship(Order order) {
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Order must be shipped before delivery.");
    }

    @Override
    public String getStatusName() {
        return "PAID";
    }
}
