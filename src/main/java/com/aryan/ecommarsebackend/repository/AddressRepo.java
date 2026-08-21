package com.aryan.ecommarsebackend.repository;

import com.aryan.ecommarsebackend.entity.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepo extends JpaRepository<AddressEntity, Integer> {
    List<AddressEntity> findByUser_Id(Integer userId);
}
