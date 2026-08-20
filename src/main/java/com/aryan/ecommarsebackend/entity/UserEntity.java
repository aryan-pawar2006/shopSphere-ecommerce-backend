package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.id.IntegralDataTypeHolder;

@Entity
@Table(name = "userEntity")
public class UserEntity {

    public UserEntity() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotBlank(message = "userName cannot be blank")
    private String userName;

    @NotBlank(message = "password cannot be blank")
    private String passWord;

    private boolean login;

    @NotBlank(message = "role cannot be blank")
    private String role;


    @JoinColumn(name = "cart_id")
    private Integer cartId;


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

    public Integer getCart() {
        return cartId;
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

    public void setCart(Integer cartId) {
        this.cartId = cartId;
    }
}