package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "cartItem")
public class CartItem {
    public CartItem()
    {

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //create cart item fields:
    @NotNull
    private  Integer id;
    @ManyToOne
    @JoinColumn(name = "cart_id")
    @NotBlank(message = "cart field cannot be blank")
    private CartEntity cart;
    @ManyToOne
    @JoinColumn(name = "product_id")
    @NotBlank(message = "this field cannot be blank")
    private ProductEntity product;
    @NotNull
    private double quantity;
    @NotNull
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

    public double getQuantity() {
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

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

}
