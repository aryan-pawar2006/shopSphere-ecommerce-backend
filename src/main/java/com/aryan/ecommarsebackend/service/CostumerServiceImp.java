package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.entity.*;
import com.aryan.ecommarsebackend.exception.CartNotFoundException;
import com.aryan.ecommarsebackend.exception.OrderNotFoundException;
import com.aryan.ecommarsebackend.exception.ProductNotFoundexception;
import com.aryan.ecommarsebackend.exception.UserNotFoundException;
import com.aryan.ecommarsebackend.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CostumerServiceImp implements CostumerService {

    private final ProductRepo productRepo;
    private final CartRepo cartRepo;
    private final CartItemRepo cartItemRepo;
    private final OrderRepo orderRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public CostumerServiceImp(ProductRepo productRepo,
                              CartRepo cartRepo,
                              CartItemRepo cartItemRepo,
                              OrderRepo orderRepo,
                              UserRepo userRepo,
                              PasswordEncoder passwordEncoder) {
        this.productRepo = productRepo;
        this.cartRepo = cartRepo;
        this.cartItemRepo = cartItemRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UserResponseDTO addUser(UserRequestDTO request) {
        if (userRepo.existsByUserName(request.getUserName())) {
            throw new IllegalArgumentException("Username already exists: " + request.getUserName());
        }

        UserEntity user = new UserEntity();
        user.setName(request.getName());
        user.setUserName(request.getUserName());
        user.setPassWord(passwordEncoder.encode(request.getPassWord()));
        user.setLogin(request.isLogin());
        user.setRole(request.getRole());

        UserEntity savedUser = userRepo.save(user);

        CartEntity cart = new CartEntity();
        cart.setUser(savedUser);
        CartEntity savedCart = cartRepo.save(cart);

        savedUser.setCart(savedCart);

        return toUserResponse(savedUser);
    }

    @Override
    @Transactional
    public CartItemResponseDTO addProductToCart(Integer userId, AddToCartRequestDTO request) {
        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));

        CartEntity cart = cartRepo.findByUser_Id(user.getId())
                .orElseThrow(() -> new CartNotFoundException("Cart not found for user: " + userId));

        ProductEntity product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundexception("Product not found: " + request.getProductId()));

        CartItem item = cartItemRepo.findByCart_IdAndProduct_Id(cart.getId(), product.getId())
                .orElseGet(CartItem::new);

        int newQuantity = request.getQuantity() + (item.getId() == null ? 0 : item.getQuantity());
        if (newQuantity > product.getStock()) {
            throw new IllegalArgumentException("Requested quantity exceeds available stock");
        }

        if (item.getId() == null) {
            item.setCart(cart);
            item.setProduct(product);
        }
        item.setQuantity(newQuantity);
        item.setPrice(product.getPrice());

        return toCartItemResponse(cartItemRepo.save(item));
    }

    @Override
    @Transactional
    public CartItemResponseDTO removeProductFromCart(Integer cartId, Integer cartItemId) {
        CartEntity cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException("Cart not found: " + cartId));

        CartItem item = cartItemRepo.findById(cartItemId)
                .orElseThrow(() -> new CartNotFoundException("Cart item not found: " + cartItemId));

        if (!item.getCart().getId().equals(cart.getId())) {
            throw new IllegalArgumentException("Cart item does not belong to this cart");
        }

        CartItemResponseDTO response = toCartItemResponse(item);
        cart.removeItem(item);
        cartItemRepo.delete(item);
        return response;
    }

    @Override
    @Transactional
    public CartItemResponseDTO updateCartItem(Integer cartItemId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        CartItem item = cartItemRepo.findById(cartItemId)
                .orElseThrow(() -> new CartNotFoundException("Cart item not found: " + cartItemId));

        if (quantity > item.getProduct().getStock()) {
            throw new IllegalArgumentException("Requested quantity exceeds available stock");
        }

        item.setQuantity(quantity);
        return toCartItemResponse(item);
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponeDTO getCart(Integer userId) {
        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));

        CartEntity cart = cartRepo.findByUser_Id(user.getId())
                .orElseThrow(() -> new CartNotFoundException("Cart not found for user: " + userId));

        CartResponeDTO response = new CartResponeDTO();
        response.setId(cart.getId());
        response.setUserId(user.getId());
        response.setCreatedAt(cart.getCreatedAt());
        response.setUpdatedAt(cart.getUpdatedAt());
        response.setCartItemList(cart.getCartItemsList().stream().map(this::toCartItemResponse).toList());
        return response;
    }

    @Override
    @Transactional
    public OrderResponseDTO placeOrder(Integer orderId) {
        OrderEntity order = orderRepo.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));

        order.setStatus("PLACED");
        return toOrderResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getAllOrders(Integer userId) {
        if (!userRepo.existsById(userId)) {
            throw new UserNotFoundException("User not found: " + userId);
        }
        return orderRepo.findByUser_Id(userId).stream().map(this::toOrderResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public String getOrderStatus(Integer orderId) {
        return orderRepo.findById(orderId)
                .map(OrderEntity::getStatus)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
    }

    private UserResponseDTO toUserResponse(UserEntity user) {
        UserResponseDTO response = new UserResponseDTO();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setUserName(user.getUserName());
        response.setLogin(user.isLogin());
        response.setRole(user.getRole());
        response.setCartId(user.getCart() == null ? null : user.getCart().getId());
        return response;
    }

    private CartItemResponseDTO toCartItemResponse(CartItem item) {
        CartItemResponseDTO response = new CartItemResponseDTO();
        response.setId(item.getId());
        response.setCartId(item.getCart().getId());
        response.setProductId(item.getProduct().getId());
        response.setQuantity(item.getQuantity());
        response.setPrice(item.getPrice());
        return response;
    }

    private OrderResponseDTO toOrderResponse(OrderEntity order) {
        OrderResponseDTO response = new OrderResponseDTO();
        response.setId(order.getId());
        response.setUserId(order.getUser().getId());
        response.setStatus(order.getStatus());
        response.setOrderedDate(order.getOrderedDate());
        response.setTotalAmount(order.getTotalAmount());
        return response;
    }
}
