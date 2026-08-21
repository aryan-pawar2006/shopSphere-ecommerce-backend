package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotBlank(message = "userName cannot be blank")
    @Column(unique = true, nullable = false)
    private String userName;

    @NotBlank(message = "password cannot be blank")
    @Column(nullable = false)
    private String passWord;

    private boolean login;

    @NotBlank(message = "role cannot be blank")
    private String role;

    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
    private CartEntity cart;

    public UserEntity() {
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getUserName() { return userName; }
    public String getPassWord() { return passWord; }
    public boolean isLogin() { return login; }
    public String getRole() { return role; }
    public CartEntity getCart() { return cart; }

    public void setId(Integer id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setUserName(String userName) { this.userName = userName; }
    public void setPassWord(String passWord) { this.passWord = passWord; }
    public void setLogin(boolean login) { this.login = login; }
    public void setRole(String role) { this.role = role; }
    public void setCart(CartEntity cart) { this.cart = cart; }
}
