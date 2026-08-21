package com.aryan.ecommarsebackend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductResponseDTO {
    private Integer id;
    private String name;
    private Integer categoryId;
    private LocalDateTime inventoryDate;
    private Integer stock;
    private BigDecimal price;

    public ProductResponseDTO() {}

    public ProductResponseDTO(Integer id, String name, Integer categoryId,
                              LocalDateTime inventoryDate, BigDecimal price, Integer stock) {
        this.id = id;
        this.name = name;
        this.categoryId = categoryId;
        this.inventoryDate = inventoryDate;
        this.price = price;
        this.stock = stock;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Integer getCategoryId() { return categoryId; }
    public LocalDateTime getInventoryDate() { return inventoryDate; }
    public Integer getStock() { return stock; }
    public BigDecimal getPrice() { return price; }

    public void setId(Integer id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public void setInventoryDate(LocalDateTime inventoryDate) { this.inventoryDate = inventoryDate; }
    public void setStock(Integer stock) { this.stock = stock; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
