package com.aryan.ecommarsebackend.dto;

import jakarta.validation.constraints.NotNull;

public class AddToCartRequestDTO {

    @NotNull
    private Integer userId;

    @NotNull
    private Integer productId;

    @NotNull
    private Double quantity;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }
}