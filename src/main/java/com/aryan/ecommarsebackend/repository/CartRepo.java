package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepo extends JpaRepository<CartEntity,Integer> {
}
