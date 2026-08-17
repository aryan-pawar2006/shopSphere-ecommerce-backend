package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepo extends JpaRepository<OrderEntity,Integer> {
}
