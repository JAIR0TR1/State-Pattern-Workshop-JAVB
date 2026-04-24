package com.example.order.service;

import com.example.order.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {
    private final Map<String, Order> orderRepository = new ConcurrentHashMap<>();

    public Order createOrder(String customerName) {
        Order order = new Order(customerName);
        orderRepository.put(order.getId(), order);
        return order;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orderRepository.values());
    }

    public Order getOrder(String id) {
        Order order = orderRepository.get(id);
        if (order == null) throw new IllegalArgumentException("Order not found with ID: " + id);
        return order;
    }

    public void payOrder(String id) {
        getOrder(id).pay();
    }

    public void shipOrder(String id) {
        getOrder(id).ship();
    }

    public void deliverOrder(String id) {
        getOrder(id).deliver();
    }
}
