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
    OrderEntity()
    {

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //create field fr order :
    @NotNull
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    @NotBlank(message = "user cannot be blank")
    private  UserEntity user;
    @NotBlank(message = "status field cannot be blank")
    private String status;
    @NotBlank(message = "their must have to be some ordered date!")
    private LocalDateTime orderedDate;
    @NotNull
    private double totalAmount;



    public Integer getId() {
        return id;
    }

    public UserEntity getUser() {
        return user;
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

    public void setUser(UserEntity user) {
        this.user = user;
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
