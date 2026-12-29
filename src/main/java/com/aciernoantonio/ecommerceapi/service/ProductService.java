package com.aciernoantonio.ecommerceapi.service;

import com.aciernoantonio.ecommerceapi.dto.request.ProductRequest;
import com.aciernoantonio.ecommerceapi.dto.response.ProductResponse;
import com.aciernoantonio.ecommerceapi.entity.Product;
import com.aciernoantonio.ecommerceapi.exception.CategoryNotFoundException;
import com.aciernoantonio.ecommerceapi.exception.ProductNotFoundException;
import com.aciernoantonio.ecommerceapi.mapper.ProductMapper;
import com.aciernoantonio.ecommerceapi.repository.CategoryRepository;
import com.aciernoantonio.ecommerceapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    public ProductResponse getProductById(Long id) {
        return ProductMapper.toDTO(productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found")));
    }

    public ProductResponse saveProduct(ProductRequest productRequest) {
        Product product = ProductMapper.toEntity(productRequest);
        product.setCategory(categoryRepository.findById(productRequest.getCategoryId()).orElseThrow(() -> new CategoryNotFoundException("Category not found")));
        return ProductMapper.toDTO(productRepository.save(product));
    }

    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        Product existingProduct = productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found"));
        existingProduct.setName(productRequest.getName());
        existingProduct.setCategory(categoryRepository.findById(productRequest.getCategoryId()).orElseThrow(() -> new CategoryNotFoundException("Category not found")));
        existingProduct.setPrice(productRequest.getPrice());
        existingProduct.setStock(productRequest.getStock());
        existingProduct.setDescription(productRequest.getDescription());
        return ProductMapper.toDTO(productRepository.save(existingProduct));
    }

    public void deleteProduct(Long id) {
        if(!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Product not found");
        }
        productRepository.deleteById(id);
    }

}
