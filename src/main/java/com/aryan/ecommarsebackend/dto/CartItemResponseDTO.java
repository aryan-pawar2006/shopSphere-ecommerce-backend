package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.CartEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;

public class CartItemResponseDTO {
    private Integer id;
    private CartEntity cart;
    private ProductEntity product;
    private Double quantity;
    private Integer price;

    public Integer getId() {
        return id;
    }

    public CartEntity getCart() {
        return cart;
    }

    public ProductEntity getProduct() {
        return product;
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

    public void setCart(CartEntity cart) {
        this.cart = cart;
    }

    public void setProduct(ProductEntity product) {
        this.product = product;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
