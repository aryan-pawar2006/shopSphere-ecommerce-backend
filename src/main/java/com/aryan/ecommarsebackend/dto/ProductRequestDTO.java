package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.CategoryEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.Category;

import java.time.LocalDateTime;

public class ProductRequestDTO {
    //here write the fields that we want to use to pass from request :
    @NotBlank(message = "message cannot be blank!")
    private String name;
    @NotNull(message = "category cannot be blank!")
    private CategoryEntity category;
    @NotNull(message = "this field cannot be blank!")
    private LocalDateTime inventoryDate;
    @NotNull(message = "their must have to be some stack!")
    private Double stack;
    @NotNull(message = "price cannot be null!")
    private Integer price;

    //create  getter and setter for this:

    public String getName() {
        return name;
    }

    public CategoryEntity getCategory() {
        return category;
    }

    public LocalDateTime getInventoryDate() {
        return inventoryDate;
    }

    public Double getStack() {
        return stack;
    }

    public Integer getPrice() {
        return price;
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

    public void setStack(Double stack) {
        this.stack = stack;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
