package com.aryan.ecommarsebackend.entity;

public class Address {
    //create field for address:
    private Integer id;
    private String user;
    private String addressLine;
    private Integer pincode;
    private String city;
    private String state;

    public Address(Integer id, String user, String addressLine, Integer pincode, String city, String state) {
        this.id = id;
        this.user = user;
        this.addressLine = addressLine;
        this.pincode = pincode;
        this.city = city;
        this.state = state;
    }

    public Integer getId() {
        return id;
    }

    public String getUser() {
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

    public void setUser(String user) {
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
