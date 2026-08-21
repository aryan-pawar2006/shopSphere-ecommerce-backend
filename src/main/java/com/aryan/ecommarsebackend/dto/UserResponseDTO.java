package com.aryan.ecommarsebackend.dto;

public class UserResponseDTO {
    private Integer id;
    private String name;
    private String userName;
    private boolean login;
    private String role;
    private Integer cartId;

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getUserName() { return userName; }
    public boolean isLogin() { return login; }
    public String getRole() { return role; }
    public Integer getCartId() { return cartId; }

    public void setId(Integer id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setUserName(String userName) { this.userName = userName; }
    public void setLogin(boolean login) { this.login = login; }
    public void setRole(String role) { this.role = role; }
    public void setCartId(Integer cartId) { this.cartId = cartId; }
}
