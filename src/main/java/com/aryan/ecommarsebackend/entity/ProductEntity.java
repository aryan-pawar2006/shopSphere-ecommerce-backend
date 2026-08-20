package com.aryan.ecommarsebackend.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "productEntity")
public class ProductEntity {
    public ProductEntity() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "name  cannot remain blank!")
    private String name;

    @JoinColumn(name = "category_id")
    @NotNull(message = "category field cannot be blank")
    private Integer categoryId;
    @NotNull(message = "this field cannot be blank")
    private LocalDateTime inventoryDate;
    @NotNull(message = "stack cannot be null")
    private double stack;
    @NotNull(message = "price cannot be null")
    private Integer price;


    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getCategory() {
        return categoryId;
    }

    public LocalDateTime getInventoryDate() {
        return inventoryDate;
    }

    public double getStack() {
        return stack;
    }

    public Integer getPrice() {
        return price;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public void setInventoryDate(LocalDateTime inventoryDate) {
        this.inventoryDate = inventoryDate;
    }

    public void setStack(double stack) {
        this.stack = stack;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

}
