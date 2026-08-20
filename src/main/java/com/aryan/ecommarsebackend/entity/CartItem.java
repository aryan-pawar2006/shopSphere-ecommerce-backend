package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "cartItem")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name = "cart_id", nullable = false)
    private Integer cartId;


    @JoinColumn(name = "product_id", nullable = false)
    private Integer productId;

    @NotNull(message = "quantity cannot be null")
    private Double quantity;

    @NotNull(message = "quantity cannot be null")
    private Integer price;

    public CartItem() {
    }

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

    public void setProduct(Integer productID) {
        this.productId = productID;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}