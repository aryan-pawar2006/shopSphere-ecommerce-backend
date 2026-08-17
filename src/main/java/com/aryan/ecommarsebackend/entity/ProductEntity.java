package com.aryan.ecommarsebackend.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
@Entity
@Table(name = "productEntity")
public class ProductEntity {
    public ProductEntity(){

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //create the product entity:
    @NotNull
    private Integer id;
    @NotBlank(message = "name  cannot remain blank!")
    private String name;
    @ManyToOne
    @JoinColumn(name = "category_id")
    @NotNull(message = "category field cannot be blank")
    private CategoryEntity category;
    @NotNull(message = "this field cannot be blank")
    private LocalDateTime inventoryDate;
    @NotNull
    private double stack;
    @NotNull
    private Integer price;

    //create constructor for this:



    //generate getter and setter:

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CategoryEntity getCategory() {
        return category;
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

    public void setCategory(CategoryEntity category) {
        this.category = category;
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
