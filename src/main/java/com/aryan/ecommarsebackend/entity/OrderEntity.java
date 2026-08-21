package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @NotBlank(message = "status field cannot be blank")
    @Column(nullable = false)
    private String status;

    @NotNull(message = "ordered date cannot be null")
    @Column(nullable = false)
    private LocalDateTime orderedDate;

    @NotNull(message = "total amount cannot be null")
    @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItemsEntity> items = new ArrayList<>();

    public OrderEntity() {}

    public Integer getId() { return id; }
    public UserEntity getUser() { return user; }
    public String getStatus() { return status; }
    public LocalDateTime getOrderedDate() { return orderedDate; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public List<OrderItemsEntity> getItems() { return items; }

    public void setId(Integer id) { this.id = id; }
    public void setUser(UserEntity user) { this.user = user; }
    public void setStatus(String status) { this.status = status; }
    public void setOrderedDate(LocalDateTime orderedDate) { this.orderedDate = orderedDate; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public void setItems(List<OrderItemsEntity> items) { this.items = items; }

    public void addItem(OrderItemsEntity item) {
        items.add(item);
        item.setOrder(this);
    }
}
