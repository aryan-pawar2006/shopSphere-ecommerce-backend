package com.aryan.ecommarsebackend.dto;

import java.math.BigDecimal;

public class CartItemResponseDTO {
    private Integer id;
    private Integer cartId;
    private Integer productId;
    private Integer quantity;
    private BigDecimal price;

    public Integer getId() { return id; }
    public Integer getCartId() { return cartId; }
    public Integer getProductId() { return productId; }
    public Integer getQuantity() { return quantity; }
    public BigDecimal getPrice() { return price; }

    public void setId(Integer id) { this.id = id; }
    public void setCartId(Integer cartId) { this.cartId = cartId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
