package com.aryan.ecommarsebackend.controller;

import com.aryan.ecommarsebackend.dto.CategoryRequestDTO;
import com.aryan.ecommarsebackend.dto.CategoryResponseDTO;
import com.aryan.ecommarsebackend.dto.ProductRequestDTO;
import com.aryan.ecommarsebackend.dto.ProductResponseDTO;
import com.aryan.ecommarsebackend.entity.CategoryEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;
import com.aryan.ecommarsebackend.service.AdminService;
import com.aryan.ecommarsebackend.service.AdminServiceImp;
import jdk.jfr.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {

    //make default constructor:
    public AdminController()
    {

    }

    @Autowired
    private AdminServiceImp admin;//dependancy
    @PostMapping("/add")
    public ResponseEntity<ProductResponseDTO> addProduct(@RequestBody ProductRequestDTO product)
    {
       return admin.addProduct(product);
    }
    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<ProductResponseDTO> deleteProduct(@PathVariable Integer productId)
    {
        return admin.deleteProduct(productId);
    }
    @PutMapping("/update/proId/{productId}/product/{product}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable  Integer productId, @PathVariable  ProductRequestDTO product)
    {
        return admin.updateProduct(productId,product);
    }
    @PutMapping("/updateStack/productId/{productId}/newstack/{newStack}")
    public ResponseEntity<ProductResponseDTO> updateStack(@PathVariable  Integer productId, @PathVariable  Double newStack)
    {
        return admin.updateStack(productId,newStack);
    }
    @PostMapping("/addCategory")
    public ResponseEntity<CategoryResponseDTO> addCategory(@RequestBody CategoryRequestDTO category)
    {
        return admin.addCategory(category);
    }
    @DeleteMapping("/removeCategory/{categoryId}")
    public ResponseEntity<CategoryResponseDTO> removeCategory(@PathVariable  Integer categoryId)
    {
        return admin.removeCategory(categoryId);
    }
    @GetMapping("/getProduct/{productId}")
    public ResponseEntity<ProductResponseDTO> getProduct(@PathVariable  Integer productId)
    {
        return admin.getProduct(productId);
    }
    @GetMapping("/getAllProduct")
    public ResponseEntity<List<ProductResponseDTO>> getAllProduct()
    {
        List<ProductResponseDTO> list=admin.getAllProduct();
        return ResponseEntity.of(Optional.ofNullable(list));
    }
    @GetMapping("/getAllCategory")
    public ResponseEntity getAllCategory()
    {
        List<CategoryResponseDTO> list=admin.getAllCategory();
        return ResponseEntity.of(Optional.ofNullable(list));
    }
}
