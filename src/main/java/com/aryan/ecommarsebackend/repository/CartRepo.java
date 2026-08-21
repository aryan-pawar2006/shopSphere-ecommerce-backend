package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepo extends JpaRepository<CartEntity, Integer> {
    Optional<CartEntity> findByUser_Id(Integer userId);
}
