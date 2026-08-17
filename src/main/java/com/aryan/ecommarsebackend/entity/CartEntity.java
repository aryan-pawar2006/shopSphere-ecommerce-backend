package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;
@Entity
@Table(name="cartEntity")
public class CartEntity {
    public CartEntity()
    {

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    private Integer id;
    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
    @NotBlank(message = "their must have some value in inventory date")
    private LocalDateTime createdAt;
    @NotBlank(message = "their must have some value in inventory date")

    private  LocalDateTime UpdatedAt;
    @OneToMany
    @JoinColumn(name = "user")
    @NotBlank(message = "cartItem field cannot be blank")
    private List<CartItem> cartItemsList;


    public CartEntity(UserEntity user,LocalDateTime createdAt,LocalDateTime updatedAt,List<CartItem> list)
    {
        this.user=user;
        this.createdAt=createdAt;
        this.UpdatedAt=updatedAt;
        this.cartItemsList=list;
    }
    public List<CartItem> getCartItemsList() {
        return cartItemsList;
    }

    public Integer getId() {
        return id;
    }

    public UserEntity getUser() {
        return user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return UpdatedAt;
    }

    public void setCartItemsList(List<CartItem> cartItemsList) {
        this.cartItemsList = cartItemsList;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        UpdatedAt = updatedAt;
    }
}
