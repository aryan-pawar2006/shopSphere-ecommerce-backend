package com.aryan.ecommarsebackend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderResponseDTO {
    private Integer id;
    private Integer userId;
    private String status;
    private LocalDateTime orderedDate;
    private BigDecimal totalAmount;

    public OrderResponseDTO() {}

    public Integer getId() { return id; }
    public Integer getUserId() { return userId; }
    public String getStatus() { return status; }
    public LocalDateTime getOrderedDate() { return orderedDate; }
    public BigDecimal getTotalAmount() { return totalAmount; }

    public void setId(Integer id) { this.id = id; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public void setStatus(String status) { this.status = status; }
    public void setOrderedDate(LocalDateTime orderedDate) { this.orderedDate = orderedDate; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
}
