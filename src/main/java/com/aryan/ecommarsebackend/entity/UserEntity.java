package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "userEntity")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotBlank(message = "userName field cannot be blank!")
    private String userName;

    @NotBlank(message = "password field cannot be blank")
    private String passWord;

    private boolean login;

    @NotBlank(message = "role cannot be blank")
    private String role;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private CartEntity cart;

    // constructors, getters, setters


    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(@NotBlank(message = "name cannot be blank") String name) {
        this.name = name;
    }

    public void setUserName(@NotBlank(message = "userName field cannot be blank!") String userName) {
        this.userName = userName;
    }

    public void setPassWord(@NotBlank(message = "password field cannot be blank") String passWord) {
        this.passWord = passWord;
    }

    public void setLogin(boolean login) {
        this.login = login;
    }

    public void setRole(@NotBlank(message = "role cannot be blank") String role) {
        this.role = role;
    }

    public void setCart(CartEntity cart) {
        this.cart = cart;
    }

    public Integer getId() {
        return id;
    }

    public @NotBlank(message = "name cannot be blank") String getName() {
        return name;
    }

    public @NotBlank(message = "userName field cannot be blank!") String getUserName() {
        return userName;
    }

    public @NotBlank(message = "password field cannot be blank") String getPassWord() {
        return passWord;
    }

    public boolean isLogin() {
        return login;
    }

    public @NotBlank(message = "role cannot be blank") String getRole() {
        return role;
    }

    public CartEntity getCart() {
        return cart;
    }

    public String getPassword() {
        return passWord;
    }
}