package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.entity.CartEntity;
import com.aryan.ecommarsebackend.entity.CartItem;
import com.aryan.ecommarsebackend.entity.OrderEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface CostumerService {
    public ResponseEntity<ProductResponseDTO> addProductToCart(ProductRequestDTO product, Integer id);
    public ResponseEntity<CartItemResponseDTO> removeProductFromCart(Integer cartId, Integer productId);
    public ResponseEntity<CartItemResponseDTO>  updateCartItem(Integer cartItemId,Double quantity);
    public ResponseEntity<CartResponeDTO> getCart(Integer id);
    public ResponseEntity<OrderResponseDTO> placeOrder(Integer orderId);
    public List<OrderResponseDTO> getAllOrders(Integer id);
    public String getOrderStatus(Integer orderId);
}
