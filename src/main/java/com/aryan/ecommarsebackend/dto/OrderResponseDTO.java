package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.UserEntity;

import java.time.LocalDateTime;

public class OrderResponseDTO {
    private int id;
    private Integer userId;
    private String status;
    private LocalDateTime orderedDate;
    private Double totalAmount;

    public OrderResponseDTO(Integer id, UserEntity user, String status, LocalDateTime orderedDate, double totalAmount) {
    }

    public OrderResponseDTO() {

    }

    public int getId() {
        return id;
    }

    public Integer getUser() {
        return userId;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getOrderedDate() {
        return orderedDate;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUser(Integer userId) {
        this.userId = userId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setOrderedDate(LocalDateTime orderedDate) {
        this.orderedDate = orderedDate;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
