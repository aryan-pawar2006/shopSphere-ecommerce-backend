package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.CartEntity;

public class UserResponseDTO {
    private Integer id;
    private String name;
    private String userName;
    private String passWord;
    private boolean login;
    private String role;
    private CartEntity cart;


    public UserResponseDTO()
    {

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

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public void setLogin(boolean login) {
        this.login = login;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setCart(CartEntity cart) {
        this.cart = cart;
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

    public String getPassWord() {
        return passWord;
    }

    public boolean isLogin() {
        return login;
    }

    public String getRole() {
        return role;
    }

    public CartEntity getCart() {
        return cart;
    }
}
