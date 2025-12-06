package com.avishek.EcommerceBackEnd.repo;

import com.avishek.EcommerceBackEnd.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderRepo extends JpaRepository<Order,Long> {
    Optional<Order> findByOrderId(String orderId);
}
