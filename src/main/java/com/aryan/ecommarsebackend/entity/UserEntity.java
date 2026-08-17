package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "userEntity")
public class UserEntity {
    UserEntity()
    {

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //create use entity:
    @NotNull
    private Integer id;
    @NotBlank(message = "name cannot be blank")
    private String name;
    @NotBlank(message = "userName field cannot be blank!")
    private String userName;
    @NotBlank(message = "password field cannot be blank")
    private String password;
    @NotBlank(message = "this login field cannot be blank")
    private boolean login;
    @NotBlank(message = "role cannot be blank")
    private String role;
    @ManyToOne
    @JoinColumn(name = "cart_id")
    @NotBlank(message = "add some value in cart field")
    private CartEntity cart;

    //generate constructor getter ans setter:

    public CartEntity getCart() {
        return cart;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public boolean isLogin() {
        return login;
    }

    public String getRole() {
        return role;
    }

    public void setCart(CartEntity cart) {
        this.cart = cart;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setLogin(boolean login) {
        this.login = login;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
