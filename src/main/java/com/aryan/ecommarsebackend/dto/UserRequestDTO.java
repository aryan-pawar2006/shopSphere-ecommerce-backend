package com.aryan.ecommarsebackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserRequestDTO {

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotBlank(message = "username cannot be blank")
    private String userName;

    @NotBlank(message = "password cannot be blank")
    private String passWord;

    @NotNull(message = "logi field cannot be null")
    private Boolean login;

    @NotBlank(message = "role cannot be blank")
    private String role;

    public UserRequestDTO() {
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
}