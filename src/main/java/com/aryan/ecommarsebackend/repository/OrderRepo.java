package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepo extends JpaRepository<OrderEntity, Integer> {
    List<OrderEntity> findByUser_Id(Integer userId);
}
