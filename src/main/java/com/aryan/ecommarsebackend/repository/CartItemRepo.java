package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepo extends JpaRepository<CartItem, Integer> {
    Optional<CartItem> findByCart_IdAndProduct_Id(Integer cartId, Integer productId);
}
