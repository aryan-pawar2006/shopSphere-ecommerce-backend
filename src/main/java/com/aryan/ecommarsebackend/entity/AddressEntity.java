package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "Address")
public class AddressEntity {
    AddressEntity()
    {

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //create field for address:
    @NotNull(message = "id cannot be null!")
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    @NotBlank(message = "user cannot be blank!")
    private UserEntity user;
    @NotBlank(message = "address cannot be blank!")
    private String addressLine;
    @NotNull(message = "their must have value to pin code!")
    private Integer pincode;
    @NotBlank(message = "city field cannot be blank!")
    private String city;
    @NotBlank(message = "state cannot be blank!")
    private String state;

    public Integer getId() {
        return id;
    }

    public UserEntity getUser() {
        return user;
    }

    public String getAddressLine() {
        return addressLine;
    }

    public Integer getPincode() {
        return pincode;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setAddressLine(String addressLine) {
        this.addressLine = addressLine;
    }

    public void setPincode(Integer pincode) {
        this.pincode = pincode;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }
}
