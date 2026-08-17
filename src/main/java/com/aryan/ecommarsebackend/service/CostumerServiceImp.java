package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.entity.*;
import com.aryan.ecommarsebackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class CostumerServiceImp implements CostumerService{
    @Autowired
    ProductRepo productRepo;
    @Autowired
    CartRepo cartrepo;
    @Autowired
    CartItemRepo cartItemRepo;
    @Autowired
    OrderRepo orderRepo;
    @Autowired
    UserRepo userRepo;

    @Override
    public ResponseEntity<UserResponseDTO> addUser(UserRequestDTO userRequestDTO) {

        // 1. Create User
        UserEntity user = new UserEntity();

        user.setName(userRequestDTO.getName());
        user.setUserName(userRequestDTO.getUserName());
        user.setLogin(userRequestDTO.isLogin());
        user.setPassWord(userRequestDTO.getPassWord());
        user.setRole(userRequestDTO.getRole());

        // 2. Save User first
        UserEntity savedUser = userRepo.save(user);

        // 3. Create Cart
        CartEntity cart = new CartEntity();

        // 4. Connect Cart with saved User
        cart.setUser(savedUser);

        // 5. Save Cart
        CartEntity savedCart = cartrepo.save(cart);

        // 6. Connect User with Cart
        savedUser.setCart(savedCart);

        // 7. Save User again
        userRepo.save(savedUser);

        // 8. Create response
        UserResponseDTO responseDTO = new UserResponseDTO();

        responseDTO.setId(savedUser.getId());
        responseDTO.setName(savedUser.getName());
        responseDTO.setRole(savedUser.getRole());
        responseDTO.setLogin(savedUser.isLogin());
        responseDTO.setPassWord(savedUser.getPassword());
        responseDTO.setCart(savedUser.getCart());

        return ResponseEntity.ok(responseDTO);
    }
    @Override
    public ResponseEntity<ProductResponseDTO> addProductToCart(Integer userId,ProductRequestDTO product) {
        UserEntity user=userRepo.findById(userId)
                .orElseThrow(()-> new RuntimeException("user  not  found with id: "+userId));
        CartEntity userCart=user.getCart();

        ProductEntity product1=new ProductEntity();
        product1.setName(product.getName());
        product1.setPrice(product.getPrice());
        product1.setInventoryDate(product.getInventoryDate());
        product1.setCategory(product.getCategory());
        product1.setStack(product.getStack());

        CartItem cartitem =new CartItem();

        cartitem.setId(product1.getId());
        cartitem.setProduct(product1);
        cartitem.setPrice(product1.getPrice());
        cartitem.setCart(userCart);
        cartitem.setQuantity(product1.getStack());

        userCart.getCartItemsList().add(cartitem);

        ProductResponseDTO responseDTO=new ProductResponseDTO();

        responseDTO.setId(product1.getId());
        responseDTO.setName(product1.getName());
        responseDTO.setInventory_Date(product1.getInventoryDate());
        responseDTO.setPrice(product1.getPrice());
        responseDTO.setCategory(product1.getCategory());
        responseDTO.setStack(product1.getStack());

        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<CartItemResponseDTO> removeProductFromCart(Integer cartId, Integer cartItemId) {
        CartEntity cart=cartrepo.getReferenceById(cartId);
        CartItem item=cartItemRepo.getReferenceById(cartItemId);
        cart.getCartItemsList().remove(item);

        CartItemResponseDTO responseDTO=new CartItemResponseDTO();

        responseDTO.setCart(item.getCart());
        responseDTO.setProduct(item.getProduct());
        responseDTO.setQuantity(item.getQuantity());
        responseDTO.setPrice(item.getPrice());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<CartItemResponseDTO> updateCartItem(Integer cartItemId, Double quantity) {
          CartItem cartitem=cartItemRepo.getReferenceById(cartItemId);
          cartitem.setQuantity(quantity);

          CartItemResponseDTO responseDTO=new CartItemResponseDTO();
        responseDTO.setCart(cartitem.getCart());
        responseDTO.setProduct(cartitem.getProduct());
        responseDTO.setQuantity(cartitem.getQuantity());
        responseDTO.setPrice(cartitem.getPrice());
          return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<CartResponeDTO> getCart(Integer userid) {
        UserEntity user= userRepo.getReferenceById(userid);
        CartEntity newCart=new CartEntity();
        user.setCart(newCart);

        CartResponeDTO responeDTO =new CartResponeDTO();
        responeDTO.setUser(user);
        responeDTO.setCartItemList(user.getCart().getCartItemsList());
        responeDTO.setCreatedAt(user.getCart().getCreatedAt());
        responeDTO.setUpdatedAt(user.getCart().getUpdatedAt());
        return ResponseEntity.ok(responeDTO);
    }


    @Override
    public ResponseEntity<OrderResponseDTO> placeOrder(Integer orderId) {
        OrderEntity currentOrder=orderRepo.getReferenceById(orderId);
        orderRepo.deleteById(orderId);

        OrderResponseDTO responseDTO =new OrderResponseDTO();
        responseDTO.setUser(currentOrder.getUser());
        responseDTO.setOrderedDate(currentOrder.getOrderedDate());
        responseDTO.setStatus(currentOrder.getStatus());
        responseDTO.setTotalAmount(currentOrder.getTotalAmount());

        return  ResponseEntity.ok(responseDTO);

    }

    @Override
    public List<OrderResponseDTO> getAllOrders(Integer userId) {

        List<OrderEntity> list=orderRepo.findAll();

        return list.stream()
                .map(order -> new OrderResponseDTO(
                        order.getId(),
                        order.getUser(),
                        order.getStatus(),
                        order.getOrderedDate(),
                        order.getTotalAmount()
                ))
                .toList();
    }

    @Override
    public String getOrderStatus(Integer orderId) {
        OrderEntity order=orderRepo.getReferenceById(orderId);
        return  order.getStatus();
    }

}
