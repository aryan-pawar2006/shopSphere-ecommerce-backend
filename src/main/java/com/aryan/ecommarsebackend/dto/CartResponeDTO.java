package com.aryan.ecommarsebackend.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CartResponeDTO {
    private Integer id;
    private Integer userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<CartItemResponseDTO> cartItemList;

    public Integer getId() { return id; }
    public Integer getUserId() { return userId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public List<CartItemResponseDTO> getCartItemList() { return cartItemList; }

    public void setId(Integer id) { this.id = id; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setCartItemList(List<CartItemResponseDTO> cartItemList) { this.cartItemList = cartItemList; }
}
