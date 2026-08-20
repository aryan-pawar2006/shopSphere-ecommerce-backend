package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "orderItemEntity")
public class OrderItemsEntity {
    OrderItemsEntity() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name = "order_id")
    private Integer orderId;

    @JoinColumn(name = "product_id")
    private Integer productId;
    @NotNull(message = "quantity field cannot be null")
    private double quantity;
    @NotNull(message = "price field cannot be negative ")
    private Integer price;


    public Integer getId() {
        return id;
    }

    public Integer getOrder() {
        return orderId;
    }

    public Integer getProduct() {
        return productId;
    }

    public double getQuantity() {
        return quantity;
    }

    public Integer getPrice() {
        return price;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setOrder(Integer orderId) {
        this.orderId = orderId;
    }

    public void setProduct(Integer productId) {
        this.productId = productId;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
