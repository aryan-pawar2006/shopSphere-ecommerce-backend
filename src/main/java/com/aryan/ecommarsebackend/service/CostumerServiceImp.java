package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.entity.*;
import com.aryan.ecommarsebackend.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CostumerServiceImp implements CostumerService {

    private  final ProductRepo productRepo;
    private final CartRepo cartrepo;
    private final CartItemRepo cartItemRepo;
    private final OrderRepo orderRepo;
    private final UserRepo userRepo;

    //use the constructor dependency injection:
    public CostumerServiceImp(ProductRepo productRepo, CartRepo cartrepo, CartItemRepo cartItemRepo, OrderRepo orderRepo, UserRepo userRepo) {
        this.productRepo = productRepo;
        this.cartrepo = cartrepo;
        this.cartItemRepo = cartItemRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    @Override
    public ResponseEntity<UserResponseDTO> addUser(UserRequestDTO userRequestDTO) {

        // Create User
        UserEntity user = new UserEntity();

        user.setName(userRequestDTO.getName());
        user.setUserName(userRequestDTO.getUserName());
        user.setPassWord(userRequestDTO.getPassWord());
        user.setLogin(userRequestDTO.isLogin());
        user.setRole(userRequestDTO.getRole());

        // Save user first
        UserEntity savedUser = userRepo.save(user);

        // Create cart for this user
        CartEntity cart = new CartEntity();

        cart.setUser(savedUser.getId());

        // Save cart //so that new Id will get generated automatically:
        CartEntity savedCart = cartrepo.save(cart);

        // Connect cart with user
        savedUser.setCart(savedUser.getCart());

        // Save user again
        savedUser = userRepo.save(savedUser);

        // Create response
        UserResponseDTO responseDTO = new UserResponseDTO();

        responseDTO.setId(savedUser.getId());
        responseDTO.setName(savedUser.getName());
        responseDTO.setRole(savedUser.getRole());
        responseDTO.setLogin(savedUser.isLogin());
        responseDTO.setPassWord(savedUser.getPassWord());
        responseDTO.setCart(savedUser.getCart());

        return ResponseEntity.ok(responseDTO);
    }


    @Override
    public ResponseEntity<ProductResponseDTO> addProductToCart (Integer userId, ProductRequestDTO product) {

        // Find user
        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: " + userId
                        )
                );

        // Get user's cart
        CartEntity userCart = cartrepo.findById(user.getCart())
                .orElseThrow(()->new RuntimeException("cart of user not found with id "+user.getCart()));


        //create product entity first :
        ProductEntity product1=new ProductEntity();
        product1.setName(product.getName());
        product1.setCategory(product.getCategory());
        product1.setPrice(product.getPrice());
        product1.setStack(product.getStack());
        product1.setInventoryDate(product.getInventoryDate());

        //save this product :
        ProductEntity savedProduct=productRepo.save(product1);

        CartItem cartItem=new CartItem();

        cartItem.setCart(userCart.getId());
        cartItem.setProduct(savedProduct.getId());
        cartItem.setQuantity(savedProduct.getStack());
        cartItem.setPrice(savedProduct.getPrice());

        CartItem savedItem=cartItemRepo.save(cartItem);
        //create productResponseEntity:
        ProductResponseDTO productResponse=new ProductResponseDTO();

        productResponse.setId(savedProduct.getId());
        productResponse.setCategory(savedProduct.getCategory());
        productResponse.setInventory_Date(savedProduct.getInventoryDate());
        productResponse.setStack(savedProduct.getStack());
        productResponse.setName(savedProduct.getName());
        productResponse.setPrice(savedProduct.getPrice());

        userCart.getCartItemsList().add(savedItem);
        return ResponseEntity.ok(productResponse);
    }

    @Override
    public ResponseEntity<CartItemResponseDTO> removeProductFromCart(Integer cartId, Integer cartItemId) {

        //find the corresponding cart:
        CartEntity cart = cartrepo.findById(cartId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cart not found with id: " + cartId
                        )
                );
        //find out the cartItem:
        CartItem cartItem=cartItemRepo.findById(cartId)
                        .orElseThrow(()->new RuntimeException("cartItem Not Found with cartItem id:"+cartId));
        cart.getCartItemsList().remove(cartItem);

        // Store response data before deleting
        CartItemResponseDTO responseDTO =
                new CartItemResponseDTO();

        responseDTO.setCart(cartItem.getCart());
        responseDTO.setProduct(cartItem.getProduct());
        responseDTO.setQuantity(cartItem.getQuantity());
        responseDTO.setPrice(cartItem.getPrice());
        responseDTO.setId(cartItem.getId());

        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<CartItemResponseDTO> updateCartItem(Integer cartItemId,Double quantity) {

        //we are finding the CartItem;
        CartItem cartItem = cartItemRepo.findById(cartItemId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cart item not found with id: "
                                        + cartItemId
                        )
                );

        // Validate quantity
        if (quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than 0"
            );
        }

        cartItem.setQuantity(quantity);

        // Save updated cart item
        CartItem updatedItem = cartItemRepo.save(cartItem);

        // Response
        CartItemResponseDTO responseDTO =
                new CartItemResponseDTO();

        responseDTO.setCart(updatedItem.getCart());
        responseDTO.setProduct(updatedItem.getProduct());
        responseDTO.setQuantity(updatedItem.getQuantity());
        responseDTO.setPrice(updatedItem.getPrice());

        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<CartResponeDTO> getCart(Integer userId) {

        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: " + userId
                        )
                );

        // Get existing cart
        int cartId=user.getCart();

        CartEntity cart=cartrepo.findById(cartId)
                .orElseThrow(()->new RuntimeException("cart with the given not found: "+cartId));


        CartResponeDTO responseDTO =
                new CartResponeDTO();

        responseDTO.setUser(user.getId());
        responseDTO.setCartItemList(
                cart.getCartItemsList()
        );
        responseDTO.setCreatedAt(
                cart.getCreatedAt()
        );
        responseDTO.setUpdatedAt(
                cart.getUpdatedAt()
        );

        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<OrderResponseDTO> placeOrder(Integer orderId) {

        OrderEntity currentOrder = orderRepo.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found with id: "
                                        + orderId
                        )
                );

        currentOrder.setStatus("placed");

        OrderResponseDTO responseDTO =
                new OrderResponseDTO();

        responseDTO.setUser(currentOrder.getUser());
        responseDTO.setOrderedDate(
                currentOrder.getOrderedDate()
        );
        responseDTO.setStatus(
                currentOrder.getStatus()
        );
        responseDTO.setTotalAmount(
                currentOrder.getTotalAmount()
        );

        orderRepo.deleteById(orderId);

        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public List<OrderResponseDTO> getAllOrders(Integer userId) {

        // Check whether user exists
        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: " + userId
                        )
                );

        List<OrderEntity> orders = orderRepo.findAll();

        List<OrderResponseDTO> responseList =
                new ArrayList<>();

        for (OrderEntity order : orders) {

            if (order.getUser() != null &&
                    (order.getUser()==userId)) {

                OrderResponseDTO responseDTO =
                        new OrderResponseDTO();

                responseDTO.setId(order.getId());
                responseDTO.setUser(order.getUser());
                responseDTO.setStatus(order.getStatus());
                responseDTO.setOrderedDate(
                        order.getOrderedDate()
                );
                responseDTO.setTotalAmount(
                        order.getTotalAmount()
                );

                responseList.add(responseDTO);
            }
        }

        return responseList;
    }


    @Override
    public String getOrderStatus(Integer orderId) {

        OrderEntity order = orderRepo.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found with id: "
                                        + orderId
                        )
                );

        return order.getStatus();
    }
}