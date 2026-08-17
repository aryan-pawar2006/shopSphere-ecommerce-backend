package com.aryan.ecommarsebackend.service;

import com.aryan.ecommarsebackend.dto.CategoryRequestDTO;
import com.aryan.ecommarsebackend.dto.CategoryResponseDTO;
import com.aryan.ecommarsebackend.dto.ProductRequestDTO;
import com.aryan.ecommarsebackend.dto.ProductResponseDTO;
import com.aryan.ecommarsebackend.entity.CategoryEntity;
import com.aryan.ecommarsebackend.entity.ProductEntity;
import com.aryan.ecommarsebackend.repository.CategoryRepo;
import com.aryan.ecommarsebackend.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminServiceImp implements AdminService{
    @Autowired
    ProductRepo productrepo;
    @Autowired
    CategoryRepo categoryrepo;



    @Override
    public ResponseEntity<ProductResponseDTO> addProduct(ProductRequestDTO product) {
        ProductEntity product1=new ProductEntity();
        product1.setName(product.getName());
        product1.setCategory(product.getCategory());
        product1.setStack(product.getStack());
        product1.setInventoryDate(product.getInventoryDate());
        product1.setPrice(product.getPrice());
        ProductEntity savedProduct=productrepo.save(product1);
        ProductResponseDTO responseDTO=new ProductResponseDTO();
        responseDTO.setId(savedProduct.getId());
        responseDTO.setName(savedProduct.getName());
        responseDTO.setCategory(savedProduct.getCategory());
        responseDTO.setStack(savedProduct.getStack());
        responseDTO.setPrice(savedProduct.getPrice());
        responseDTO.setInventory_Date(savedProduct.getInventoryDate());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<ProductResponseDTO> deleteProduct(Integer id) {
        ProductEntity product=productrepo.getReferenceById(id);
        productrepo.deleteById(id);
        ProductResponseDTO responseDTO=new ProductResponseDTO();
        responseDTO.setId(product.getId());
        responseDTO.setName(product.getName());
        responseDTO.setInventory_Date(product.getInventoryDate());
        responseDTO.setCategory(product.getCategory());
        responseDTO.setPrice(product.getPrice());
        responseDTO.setStack(product.getStack());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<ProductResponseDTO> updateProduct(Integer id, ProductRequestDTO product) {
        ProductEntity oldProduct=productrepo.getReferenceById(id);
        oldProduct.setName(product.getName());
        oldProduct.setCategory(product.getCategory());
        oldProduct.setStack(product.getStack());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setInventoryDate(product.getInventoryDate());

        ProductResponseDTO responseDTO=new ProductResponseDTO();
        responseDTO.setId(oldProduct.getId());
        responseDTO.setName(oldProduct.getName());
        responseDTO.setStack(oldProduct.getStack());
        responseDTO.setInventory_Date(oldProduct.getInventoryDate());
        responseDTO.setCategory(oldProduct.getCategory());
        responseDTO.setPrice(oldProduct.getPrice());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<ProductResponseDTO> updateStack(Integer id, Double stack) {
        ProductEntity newProduct=productrepo.getReferenceById(id);
        newProduct.setStack(stack);

        ProductResponseDTO responseDTO=new ProductResponseDTO();
        responseDTO.setId(newProduct.getId());
        responseDTO.setPrice(newProduct.getPrice());
        responseDTO.setName(newProduct.getName());
        responseDTO.setStack(newProduct.getStack());
        responseDTO.setInventory_Date(newProduct.getInventoryDate());
        responseDTO.setCategory(newProduct.getCategory());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<CategoryResponseDTO> addCategory(CategoryRequestDTO category) {
        CategoryEntity category1=new CategoryEntity();
        category1.setName(category.getName());
        category1.setDescription(category.getDescription());

        CategoryResponseDTO responseDTO=new CategoryResponseDTO();
        CategoryEntity savedCategory=categoryrepo.save(category1);

        responseDTO.setId(savedCategory.getId());
        responseDTO.setName(savedCategory.getName());
        responseDTO.setDescription(savedCategory.getDescription());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<CategoryResponseDTO> removeCategory(Integer id) {
        CategoryEntity category=categoryrepo.getReferenceById(id);
        categoryrepo.deleteById(id);
        CategoryResponseDTO responseDTO=new CategoryResponseDTO();
        responseDTO.setId(category.getId());
        responseDTO.setName(category.getName());
        responseDTO.setDescription(category.getDescription());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<ProductResponseDTO> getProduct(Integer id)
    {
        ProductEntity product=productrepo.getReferenceById(id);


        ProductResponseDTO responseDTO=new ProductResponseDTO();
        responseDTO.setId(product.getId());
        responseDTO.setPrice(product.getPrice());
        responseDTO.setName(product.getName());
        responseDTO.setStack(product.getStack());
        responseDTO.setInventory_Date(product.getInventoryDate());
        responseDTO.setCategory(product.getCategory());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public List<ProductResponseDTO> getAllProduct()
    {
        List<ProductEntity> list=productrepo.findAll();

        return list.stream()
                .map(product -> new ProductResponseDTO(
                        product.getId(),
                        product.getName(),
                        product.getCategory(),
                        product.getInventoryDate(),
                        product.getPrice(),
                        product.getStack()
                ))
                .toList();
    }

    @Override
    public List<CategoryResponseDTO> getAllCategory() {

        List<CategoryEntity> list=categoryrepo.findAll();
        return  list.stream()
                .map(category->new CategoryResponseDTO(
                        category.getId(),
                        category.getName(),category.getDescription()
                ))
                .toList();
    }
}
