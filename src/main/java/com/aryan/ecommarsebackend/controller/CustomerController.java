package com.aryan.ecommarsebackend.controller;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.service.CostumerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    //this is customer service dependency:
    private final CostumerService customer;

    //this is  constructor dependency injection
    public CustomerController(CostumerService costumerService) {
        this.customer = costumerService;
    }

    // ADD USER
    @PostMapping("/addUser")
    public ResponseEntity<UserResponseDTO> addUser(
            @Valid @RequestBody UserRequestDTO user) {

        return customer.addUser(user);
    }

    //this is method to add product into cart:
    @PostMapping("addProductToCart/{userId}")
    public ResponseEntity<ProductResponseDTO> addProductToCart(@PathVariable Integer userId, @RequestBody ProductRequestDTO product) {
        return customer.addProductToCart(userId, product);
    }

    //this is method to remove product from cart
    @DeleteMapping("/delete/cartId/{cartId}/product/{productId}")
    public ResponseEntity<CartItemResponseDTO> removeProductFromCart(
            @PathVariable Integer cartId,
            @PathVariable Integer productId) {

        return customer.removeProductFromCart(cartId, productId);
    }

    @PutMapping("/update/cartitemid/{cartItemId}/quantity/{quantity}")
    public ResponseEntity<CartItemResponseDTO> updateCartItem(
            @PathVariable Integer cartItemId,
            @PathVariable Double quantity) {

        return customer.updateCartItem(cartItemId, quantity);
    }

    @GetMapping("/getcart/userId/{userId}")
    public ResponseEntity<CartResponeDTO> getCart(
            @PathVariable Integer userId) {

        return customer.getCart(userId);
    }

    @PutMapping("/placeorder/orderId/{orderId}")
    public ResponseEntity<OrderResponseDTO> placeOrder(
            @PathVariable Integer orderId) {

        return customer.placeOrder(orderId);
    }

    @GetMapping("/getallproduct/userId/{userId}")
    public List<OrderResponseDTO> getAllOrders(
            @PathVariable Integer userId) {

        return customer.getAllOrders(userId);
    }

    @GetMapping("/getstatus/orderId/{orderId}")
    public String getOrderStatus(
            @PathVariable Integer orderId) {

        return customer.getOrderStatus(orderId);
    }
}