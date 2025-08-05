package com.alperen.userapii.repository;

import com.alperen.userapii.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
