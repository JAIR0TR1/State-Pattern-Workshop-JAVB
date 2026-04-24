package com.example.order.state.impl;

import com.example.order.model.Order;
import com.example.order.state.OrderState;

public class ShippedState implements OrderState {
    @Override
    public void pay(Order order) {
        throw new IllegalStateException("Order is already paid and shipped.");
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Order is already shipped.");
    }

    @Override
    public void deliver(Order order) {
        order.setState(new DeliveredState());
    }

    @Override
    public String getStatusName() {
        return "SHIPPED";
    }
}
