package com.aryan.ecommarsebackend.controller;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.service.CostumerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CostumerService customerService;

    public CustomerController(CostumerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/addUser")
    public ResponseEntity<UserResponseDTO> addUser(@Valid @RequestBody UserRequestDTO user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.addUser(user));
    }

    @PostMapping("/addProductToCart/{userId}")
    public ResponseEntity<CartItemResponseDTO> addProductToCart(
            @PathVariable Integer userId,
            @Valid @RequestBody AddToCartRequestDTO request) {
        return ResponseEntity.ok(customerService.addProductToCart(userId, request));
    }

    @DeleteMapping("/delete/cartId/{cartId}/cartItemId/{cartItemId}")
    public ResponseEntity<CartItemResponseDTO> removeProductFromCart(
            @PathVariable Integer cartId,
            @PathVariable Integer cartItemId) {
        return ResponseEntity.ok(customerService.removeProductFromCart(cartId, cartItemId));
    }

    @PutMapping("/update/cartitemid/{cartItemId}/quantity/{quantity}")
    public ResponseEntity<CartItemResponseDTO> updateCartItem(
            @PathVariable Integer cartItemId,
            @PathVariable Integer quantity) {
        return ResponseEntity.ok(customerService.updateCartItem(cartItemId, quantity));
    }

    @GetMapping("/getcart/userId/{userId}")
    public ResponseEntity<CartResponeDTO> getCart(@PathVariable Integer userId) {
        return ResponseEntity.ok(customerService.getCart(userId));
    }

    @PutMapping("/placeorder/orderId/{orderId}")
    public ResponseEntity<OrderResponseDTO> placeOrder(@PathVariable Integer orderId) {
        return ResponseEntity.ok(customerService.placeOrder(orderId));
    }

    @GetMapping("/getallorders/userId/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders(@PathVariable Integer userId) {
        return ResponseEntity.ok(customerService.getAllOrders(userId));
    }

    @GetMapping("/getstatus/orderId/{orderId}")
    public ResponseEntity<String> getOrderStatus(@PathVariable Integer orderId) {
        return ResponseEntity.ok(customerService.getOrderStatus(orderId));
    }
}
