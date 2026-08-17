package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.CategoryRequestDTO;
import com.aryan.ecommarsebackend.dto.CategoryResponseDTO;
import com.aryan.ecommarsebackend.dto.ProductRequestDTO;
import com.aryan.ecommarsebackend.dto.ProductResponseDTO;
import com.aryan.ecommarsebackend.entity.CategoryEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;
import jdk.jfr.Category;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface AdminService {
    //create all the methods that is actually wil have access of admin:
    public ResponseEntity<ProductResponseDTO> addProduct(ProductRequestDTO product);
    public ResponseEntity<ProductResponseDTO> deleteProduct(Integer id);
    public ResponseEntity<ProductResponseDTO> updateProduct(Integer id,ProductRequestDTO product);
    public ResponseEntity<ProductResponseDTO> updateStack(Integer id,Double stack);
    public ResponseEntity<CategoryResponseDTO> addCategory(CategoryRequestDTO category);
    public ResponseEntity<CategoryResponseDTO> removeCategory(Integer id);
    public ResponseEntity<ProductResponseDTO> getProduct(Integer id);
    public List<ProductResponseDTO> getAllProduct();
    public List<CategoryResponseDTO> getAllCategory();


}
