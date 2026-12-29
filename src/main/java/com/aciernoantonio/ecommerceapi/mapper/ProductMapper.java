package com.aciernoantonio.ecommerceapi.mapper;

import com.aciernoantonio.ecommerceapi.dto.request.ProductRequest;
import com.aciernoantonio.ecommerceapi.dto.response.ProductResponse;
import com.aciernoantonio.ecommerceapi.entity.Category;
import com.aciernoantonio.ecommerceapi.entity.Product;

public class ProductMapper {

    public static ProductResponse toDTO(Product product) {
        if(product == null) return null;
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(product.getId());
        productResponse.setName(product.getName());
        productResponse.setDescription(product.getDescription());
        productResponse.setPrice(product.getPrice());
        productResponse.setStock(product.getStock());
        productResponse.setCategory(CategoryMapper.toDTO(product.getCategory()));
        return productResponse;
    }

    public static Product toEntity(ProductRequest productRequest) {
        if(productRequest == null) return null;
        Product product = new Product();
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setStock(productRequest.getStock());
        return product;
    }

}
