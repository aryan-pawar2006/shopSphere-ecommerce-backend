package com.aryan.ecommarsebackend.dto;

import com.aryan.ecommarsebackend.entity.CategoryEntity;

import java.time.LocalDateTime;

public class ProductResponseDTO {
    //write fields that we want to see in response:
    private Integer id;
    private String name;
    private CategoryEntity category;
    private LocalDateTime inventory_Date;
    private Double stack;
    private Integer price;

    public ProductResponseDTO(Integer id, String name, CategoryEntity category, LocalDateTime inventoryDate, Integer price, double stack) {
    }

    public ProductResponseDTO() {

    }

    //create getter and setter:

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CategoryEntity getCategory() {
        return category;
    }

    public LocalDateTime getInventory_Date() {
        return inventory_Date;
    }

    public Double getStack() {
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

    public void setInventory_Date(LocalDateTime inventory_Date) {
        this.inventory_Date = inventory_Date;
    }

    public void setStack(Double stack) {
        this.stack = stack;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
