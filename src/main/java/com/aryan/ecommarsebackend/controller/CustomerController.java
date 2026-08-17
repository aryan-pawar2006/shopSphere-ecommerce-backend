package com.aryan.ecommarsebackend.controller;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.entity.*;
import com.aryan.ecommarsebackend.service.CostumerService;
import com.aryan.ecommarsebackend.service.CostumerServiceImp;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    private CostumerService customer;

    public CustomerController(CostumerService costumerService)
    {
        this.customer=costumerService;
    }


    @PostMapping("/addUser")
    public ResponseEntity<UserResponseDTO> addUser(@RequestBody UserRequestDTO user)
    {
        return customer.addUser(user);
    }
    @PostMapping("/add/userId/{userid}")
    public ResponseEntity<ProductResponseDTO> addProductToCart(@PathVariable Integer userid,@RequestBody ProductRequestDTO productRequestDTO)
    {
        return customer.addProductToCart(userid, productRequestDTO);
    }

    @DeleteMapping("/delete/cartId/{cartId}/product/{productId}")
    public ResponseEntity<CartItemResponseDTO> removeProductFromCart(@PathVariable  Integer cartId, @PathVariable  Integer productId)
    {
        return customer.removeProductFromCart(cartId,productId);
    }
    @PutMapping("/update/cartitemid/{cartItemId}/quantity/{quantity}")
    public ResponseEntity<CartItemResponseDTO> updateCartItem(@PathVariable Integer cartItemId, @PathVariable Double quantity)
    {
        return customer.updateCartItem(cartItemId,quantity);
    }
    @GetMapping("/getcart/userId/{userId}")
    public ResponseEntity<CartResponeDTO> getCart(@PathVariable Integer userId)
    {
        return customer.getCart(userId);
    }
    @PutMapping("/placeorder/orderId/{orderId}")
    public ResponseEntity<OrderResponseDTO> placeOrder(@PathVariable Integer orderId)
    {
        return customer.placeOrder(orderId);
    }
    @GetMapping("/getallproduct/userId/{userId}")
    public List<OrderResponseDTO> getAllOrders(@PathVariable  Integer userId)
    {
        return  customer.getAllOrders(userId);
    }
    @GetMapping("/getstatus/orderId/{orderId}")
    public String getOrderStatus(@PathVariable Integer orderId)
    {
        return customer.getOrderStatus(orderId);
    }
}
