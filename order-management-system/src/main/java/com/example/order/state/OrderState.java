package com.example.order.state;

import com.example.order.model.Order;

/**
 * State interface defining the actions that can be performed on an Order.
 */
public interface OrderState {
    void pay(Order order);
    void ship(Order order);
    void deliver(Order order);
    String getStatusName();
}
