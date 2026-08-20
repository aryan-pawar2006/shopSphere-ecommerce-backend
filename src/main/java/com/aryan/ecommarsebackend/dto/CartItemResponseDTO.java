package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.CartEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;

public class CartItemResponseDTO {
    private Integer id;
    private Integer cartId;
    private Integer productId;
    private Double quantity;
    private Integer price;

    public Integer getId() {
        return id;
    }

    public Integer getCart() {
        return cartId;
    }

    public Integer getProduct() {
        return productId;
    }

    public Double getQuantity() {
        return quantity;
    }

    public Integer getPrice() {
        return price;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCart(Integer cartId) {
        this.cartId = cartId;
    }

    public void setProduct(Integer productId) {
        this.productId = productId;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
