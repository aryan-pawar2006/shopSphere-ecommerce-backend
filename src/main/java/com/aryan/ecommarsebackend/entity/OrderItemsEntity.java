package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "orderItemEntity")
public class OrderItemsEntity {
    OrderItemsEntity()
    {

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "order_id")
    @NotBlank(message = "this field must have to contain some value!")
    private OrderEntity order;
    @ManyToOne
    @JoinColumn(name = "product_id")
    @NotBlank(message = "product fild should have to contain some value!")
    private ProductEntity product;
    @NotNull
    private double quantity;
    @NotNull
    private Integer price;



    public Integer getId() {
        return id;
    }

    public OrderEntity getOrder() {
        return order;
    }

    public ProductEntity getProduct() {
        return product;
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

    public void setOrder(OrderEntity order) {
        this.order = order;
    }

    public void setProduct(ProductEntity product) {
        this.product = product;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
