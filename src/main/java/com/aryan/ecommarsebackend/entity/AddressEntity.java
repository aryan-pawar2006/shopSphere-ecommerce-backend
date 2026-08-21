package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "addresses")
public class AddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @NotBlank(message = "address cannot be blank!")
    @Column(nullable = false)//this anotation we are used to tell  this cannot be null .
    private String addressLine;

    @NotNull(message = "there must be a value for pin code!")
    @Column(nullable = false)
    private Integer pincode;

    @NotBlank(message = "city field cannot be blank!")
    @Column(nullable = false)
    private String city;

    @NotBlank(message = "state cannot be blank!")
    @Column(nullable = false)
    private String state;

    public AddressEntity() {}

    public Integer getId() { return id; }
    public UserEntity getUser() { return user; }
    public String getAddressLine() { return addressLine; }
    public Integer getPincode() { return pincode; }
    public String getCity() { return city; }
    public String getState() { return state; }

    public void setId(Integer id) { this.id = id; }
    public void setUser(UserEntity user) { this.user = user; }
    public void setAddressLine(String addressLine) { this.addressLine = addressLine; }
    public void setPincode(Integer pincode) { this.pincode = pincode; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
}
