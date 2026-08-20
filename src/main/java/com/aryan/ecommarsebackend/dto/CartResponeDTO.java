package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.CartItem;
import com.aryan.ecommarsebackend.entity.UserEntity;
import org.hibernate.id.IntegralDataTypeHolder;

import java.time.LocalDateTime;
import java.util.List;

public class CartResponeDTO {
    private Integer id;
    private Integer userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<CartItem> cartItemList;

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUser(Integer userId) {
        this.userId = userId;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setCartItemList(List<CartItem> cartItemList) {
        this.cartItemList = cartItemList;
    }

    public Integer getId() {
        return id;
    }

    public Integer getUser() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<CartItem> getCartItemList() {
        return cartItemList;
    }
}
