package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepo extends JpaRepository<ProductEntity,Integer> {

}
