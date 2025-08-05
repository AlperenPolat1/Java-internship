package com.alperen.userapii.service;

import com.alperen.userapii.model.Order;
import com.alperen.userapii.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order createOrder(Order order) {
        order.setOrderDate(LocalDateTime.now());

        double total = order.getProducts()
                .stream()
                .mapToDouble(p -> p.getPrice())
                .sum();
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
