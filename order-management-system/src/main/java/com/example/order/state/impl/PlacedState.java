package com.example.order.state.impl;

import com.example.order.model.Order;
import com.example.order.state.OrderState;

public class PlacedState implements OrderState {
    @Override
    public void pay(Order order) {
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Order must be paid before shipping.");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Order must be paid and shipped before delivery.");
    }

    @Override
    public String getStatusName() {
        return "PLACED";
    }
}
