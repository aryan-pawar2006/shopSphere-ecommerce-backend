package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "name cannot remain blank!")
    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryEntity category;

    @NotNull(message = "inventory date cannot be null")
    @Column(nullable = false)
    private LocalDateTime inventoryDate;

    @NotNull(message = "stock cannot be null")
    @PositiveOrZero(message = "stock cannot be negative")
    @Column(nullable = false)
    private Integer stock;

    @NotNull(message = "price cannot be null")
    @Positive(message = "price must be greater than zero")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    public ProductEntity() {}

    public Integer getId() { return id; }
    public String getName() { return name; }
    public CategoryEntity getCategory() { return category; }
    public LocalDateTime getInventoryDate() { return inventoryDate; }
    public Integer getStock() { return stock; }
    public BigDecimal getPrice() { return price; }

    public void setId(Integer id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCategory(CategoryEntity category) { this.category = category; }
    public void setInventoryDate(LocalDateTime inventoryDate) { this.inventoryDate = inventoryDate; }
    public void setStock(Integer stock) { this.stock = stock; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
