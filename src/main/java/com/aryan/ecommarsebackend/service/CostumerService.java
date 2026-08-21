package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.*;

import java.util.List;

public interface CostumerService {
    UserResponseDTO addUser(UserRequestDTO userRequestDTO);
    CartItemResponseDTO addProductToCart(Integer userId, AddToCartRequestDTO request);
    CartItemResponseDTO removeProductFromCart(Integer cartId, Integer cartItemId);
    CartItemResponseDTO updateCartItem(Integer cartItemId, Integer quantity);
    CartResponeDTO getCart(Integer userId);
    OrderResponseDTO placeOrder(Integer orderId);
    List<OrderResponseDTO> getAllOrders(Integer userId);
    String getOrderStatus(Integer orderId);
}
