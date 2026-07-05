package com.stockpilot.service;

import com.stockpilot.model.Order;
import com.stockpilot.repository.OrderRepository;

import java.util.List;

public class OrderService {

    private final OrderRepository repository = new OrderRepository();

    public void addOrder(Order order) {
        repository.save(order);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }
}