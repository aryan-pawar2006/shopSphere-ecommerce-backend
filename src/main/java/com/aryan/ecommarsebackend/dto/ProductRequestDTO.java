package com.aryan.ecommarsebackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductRequestDTO {
    @NotBlank(message = "name cannot be blank")
    private String name;
    @NotNull(message = "categoryId cannot be null")
    private Integer categoryId;
    @NotNull(message = "inventoryDate cannot be null")
    private LocalDateTime inventoryDate;
    @NotNull(message = "stock cannot be null")
    @PositiveOrZero(message = "stock cannot be negative")
    private Integer stock;
    @NotNull(message = "price cannot be null")
    @Positive(message = "price must be greater than zero")
    private BigDecimal price;

    public String getName() { return name; }
    public Integer getCategoryId() { return categoryId; }
    public LocalDateTime getInventoryDate() { return inventoryDate; }
    public Integer getStock() { return stock; }
    public BigDecimal getPrice() { return price; }

    public void setName(String name) { this.name = name; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public void setInventoryDate(LocalDateTime inventoryDate) { this.inventoryDate = inventoryDate; }
    public void setStock(Integer stock) { this.stock = stock; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
