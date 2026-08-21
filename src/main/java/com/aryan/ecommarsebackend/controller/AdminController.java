package com.aryan.ecommarsebackend.controller;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/add")
    public ResponseEntity<ProductResponseDTO> addProduct(@Valid @RequestBody ProductRequestDTO product) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.addProduct(product));
    }

    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<ProductResponseDTO> deleteProduct(@PathVariable Integer productId) {
        return ResponseEntity.ok(adminService.deleteProduct(productId));
    }

    @PutMapping("/update/proId/{productId}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @PathVariable Integer productId,
            @Valid @RequestBody ProductRequestDTO product) {
        return ResponseEntity.ok(adminService.updateProduct(productId, product));
    }

    @PutMapping("/updateStack/productId/{productId}/newstock/{newStock}")
    public ResponseEntity<ProductResponseDTO> updateStock(
            @PathVariable Integer productId,
            @PathVariable Integer newStock) {
        return ResponseEntity.ok(adminService.updateStock(productId, newStock));
    }

    @PostMapping("/addCategory")
    public ResponseEntity<CategoryResponseDTO> addCategory(@Valid @RequestBody CategoryRequestDTO category) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.addCategory(category));
    }

    @DeleteMapping("/removeCategory/{categoryId}")
    public ResponseEntity<CategoryResponseDTO> removeCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.ok(adminService.removeCategory(categoryId));
    }

    @GetMapping("/getProduct/{productId}")
    public ResponseEntity<ProductResponseDTO> getProduct(@PathVariable Integer productId) {
        return ResponseEntity.ok(adminService.getProduct(productId));
    }

    @GetMapping("/getAllProduct")
    public ResponseEntity<List<ProductResponseDTO>> getAllProduct() {
        return ResponseEntity.ok(adminService.getAllProduct());
    }

    @GetMapping("/getAllCategory")
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategory() {
        return ResponseEntity.ok(adminService.getAllCategory());
    }
}
