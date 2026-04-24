package com.example.order.model;

import com.example.order.state.OrderState;
import com.example.order.state.impl.PlacedState;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

/**
 * Context class in the State Pattern.
 * Delegates behavior to the current state object.
 */
public class Order {
    private String id;
    private String customerName;
    
    @JsonIgnore
    private OrderState state;

    public Order(String customerName) {
        this.id = UUID.randomUUID().toString();
        this.customerName = customerName;
        // Initial state is always 'Placed'
        this.state = new PlacedState();
    }

    // Methods delegated to the state
    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getCustomerName() { return customerName; }
    public void setState(OrderState state) { this.state = state; }
    public String getStatus() { return state.getStatusName(); }
}
