package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.*;
import com.aryan.ecommarsebackend.entity.CategoryEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;
import com.aryan.ecommarsebackend.exception.CategoryNotFoundException;
import com.aryan.ecommarsebackend.exception.ProductNotFoundexception;
import com.aryan.ecommarsebackend.repository.CategoryRepo;
import com.aryan.ecommarsebackend.repository.ProductRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminServiceImp implements AdminService {

    private final ProductRepo productRepo;
    private final CategoryRepo categoryRepo;

    public AdminServiceImp(ProductRepo productRepo, CategoryRepo categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public ProductResponseDTO addProduct(ProductRequestDTO request) {
        CategoryEntity category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found: " + request.getCategoryId()));

        ProductEntity product = new ProductEntity();
        applyProductRequest(product, request, category);
        return toProductResponse(productRepo.save(product));
    }

    @Override
    public ProductResponseDTO deleteProduct(Integer id) {
        ProductEntity product = findProduct(id);
        ProductResponseDTO response = toProductResponse(product);
        productRepo.delete(product);
        return response;
    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Integer id, ProductRequestDTO request) {
        ProductEntity product = findProduct(id);
        CategoryEntity category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found: " + request.getCategoryId()));

        applyProductRequest(product, request, category);
        return toProductResponse(product);
    }

    @Override
    @Transactional
    public ProductResponseDTO updateStock(Integer id, Integer stock) {
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("stock cannot be negative");
        }
        ProductEntity product = findProduct(id);
        product.setStock(stock);
        return toProductResponse(product);
    }

    @Override
    public CategoryResponseDTO addCategory(CategoryRequestDTO request) {
        CategoryEntity category = new CategoryEntity(request.getName(), request.getDescription());
        return toCategoryResponse(categoryRepo.save(category));
    }

    @Override
    public CategoryResponseDTO removeCategory(Integer id) {
        CategoryEntity category = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found: " + id));
        CategoryResponseDTO response = toCategoryResponse(category);
        categoryRepo.delete(category);
        return response;
    }

    @Override
    public ProductResponseDTO getProduct(Integer id) {
        return toProductResponse(findProduct(id));
    }

    @Override
    public List<ProductResponseDTO> getAllProduct() {
        return productRepo.findAll().stream().map(this::toProductResponse).toList();
    }

    @Override
    public List<CategoryResponseDTO> getAllCategory() {
        return categoryRepo.findAll().stream().map(this::toCategoryResponse).toList();
    }

    private ProductEntity findProduct(Integer id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundexception("Product not found: " + id));
    }

    private void applyProductRequest(ProductEntity product, ProductRequestDTO request, CategoryEntity category) {
        product.setName(request.getName());
        product.setCategory(category);
        product.setStock(request.getStock());
        product.setInventoryDate(request.getInventoryDate());
        product.setPrice(request.getPrice());
    }

    private ProductResponseDTO toProductResponse(ProductEntity product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getCategory().getId(),
                product.getInventoryDate(),
                product.getPrice(),
                product.getStock()
        );
    }

    private CategoryResponseDTO toCategoryResponse(CategoryEntity category) {
        return new CategoryResponseDTO(category.getId(), category.getName(), category.getDescription());
    }
}
