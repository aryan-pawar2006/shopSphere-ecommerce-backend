package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import tools.jackson.databind.ext.javatime.deser.LocalDateDeserializer;

import java.time.LocalDateTime;

@Entity
@Table(name = "orderEntity")
public class OrderEntity {
    OrderEntity() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name = "user_id")
    private Integer userId;
    @NotBlank(message = "status field cannot be blank")
    private String status;
    @NotNull(message = "their must have to be some ordered date!")
    private LocalDateTime orderedDate;
    @NotNull(message = "totalAmountField cannot be NotNull")
    private double totalAmount;


    public Integer getId() {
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

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setId(Integer id) {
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

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
