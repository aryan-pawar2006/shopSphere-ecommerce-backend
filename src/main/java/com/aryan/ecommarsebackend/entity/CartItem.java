package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "cart_items", uniqueConstraints = @UniqueConstraint(columnNames = {"cart_id", "product_id"}))
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cart_id", nullable = false)
    private CartEntity cart;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private ProductEntity product;

    @NotNull(message = "quantity cannot be null")
    @Positive(message = "quantity must be greater than zero")
    @Column(nullable = false)
    private Integer quantity;

    @NotNull(message = "price cannot be null")
    @Positive(message = "price must be greater than zero")
    @Column(nullable = false)
    private java.math.BigDecimal price;

    public CartItem() {}

    public Integer getId() { return id; }
    public CartEntity getCart() { return cart; }
    public ProductEntity getProduct() { return product; }
    public Integer getQuantity() { return quantity; }
    public java.math.BigDecimal getPrice() { return price; }

    public void setId(Integer id) { this.id = id; }
    public void setCart(CartEntity cart) { this.cart = cart; }
    public void setProduct(ProductEntity product) { this.product = product; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setPrice(java.math.BigDecimal price) { this.price = price; }
}
