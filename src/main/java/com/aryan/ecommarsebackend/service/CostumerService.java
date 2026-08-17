package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.entity.CartEntity;
import com.aryan.ecommarsebackend.entity.CartItem;
import com.aryan.ecommarsebackend.entity.OrderEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface CostumerService {
    public ResponseEntity<UserResponseDTO> addUser(UserRequestDTO userRequestDTO);

    public ResponseEntity<ProductResponseDTO> addProductToCart(Integer userID,ProductRequestDTO product);
    public ResponseEntity<CartItemResponseDTO> removeProductFromCart(Integer cartId, Integer productId);
    public ResponseEntity<CartItemResponseDTO>  updateCartItem(Integer cartItemId,Double quantity);
    public ResponseEntity<CartResponeDTO> getCart(Integer id);
    public ResponseEntity<OrderResponseDTO> placeOrder(Integer orderId);
    public List<OrderResponseDTO> getAllOrders(Integer id);
    public String getOrderStatus(Integer orderId);
}
