package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.CartEntity;
import com.aryan.ecommarsebackend.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepo extends JpaRepository<CartItem,Integer> {
}
