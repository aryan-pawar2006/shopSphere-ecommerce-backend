package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.CartEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserRequestDTO {
    @NotBlank
    private String name;
    @NotBlank
    private String userName;
    @NotBlank
    private String passWord;
    @NotBlank
    private boolean login;
    @NotBlank
    private String role;

    public UserRequestDTO()
    {

    }

    public @NotBlank String getName() {
        return name;
    }

    public @NotBlank String getUserName() {
        return userName;
    }

    public @NotBlank String getPassWord() {
        return passWord;
    }

    public @NotBlank boolean isLogin() {
        return login;
    }

    public @NotBlank String getRole() {
        return role;
    }
    public void setName(@NotBlank String name) {
        this.name = name;
    }

    public void setUserName(@NotBlank String userName) {
        this.userName = userName;
    }

    public void setPassWord(@NotBlank String passWord) {
        this.passWord = passWord;
    }

    public void setLogin(@NotBlank boolean login) {
        this.login = login;
    }

    public void setRole(@NotBlank String role) {
        this.role = role;
    }

}
