package com.aryan.ecommarsebackend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AddToCartRequestDTO {
    @NotNull(message = "productId cannot be null")
    private Integer productId;

    @NotNull(message = "quantity cannot be null")
    @Positive(message = "quantity must be greater than zero")
    private Integer quantity;

    public Integer getProductId() { return productId; }
    public Integer getQuantity() { return quantity; }

    public void setProductId(Integer productId) { this.productId = productId; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
