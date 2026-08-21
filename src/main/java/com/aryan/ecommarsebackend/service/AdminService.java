package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.CategoryRequestDTO;
import com.aryan.ecommarsebackend.dto.CategoryResponseDTO;
import com.aryan.ecommarsebackend.dto.ProductRequestDTO;
import com.aryan.ecommarsebackend.dto.ProductResponseDTO;

import java.util.List;

public interface AdminService {
    ProductResponseDTO addProduct(ProductRequestDTO product);
    ProductResponseDTO deleteProduct(Integer id);
    ProductResponseDTO updateProduct(Integer id, ProductRequestDTO product);
    ProductResponseDTO updateStock(Integer id, Integer stock);
    CategoryResponseDTO addCategory(CategoryRequestDTO category);
    CategoryResponseDTO removeCategory(Integer id);
    ProductResponseDTO getProduct(Integer id);
    List<ProductResponseDTO> getAllProduct();
    List<CategoryResponseDTO> getAllCategory();
}
