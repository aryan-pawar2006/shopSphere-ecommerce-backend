package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.OrderItemsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepo extends JpaRepository<OrderItemsEntity, Integer> {
}
