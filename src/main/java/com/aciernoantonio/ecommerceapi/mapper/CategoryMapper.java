package com.aciernoantonio.ecommerceapi.mapper;

import com.aciernoantonio.ecommerceapi.dto.request.CategoryRequest;
import com.aciernoantonio.ecommerceapi.dto.response.CategoryResponse;
import com.aciernoantonio.ecommerceapi.entity.Category;

public class CategoryMapper {
    public static CategoryResponse toDTO(Category category) {
        if(category == null) return null;
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(category.getId());
        categoryResponse.setName(category.getName());
        categoryResponse.setDescription(category.getDescription());

        return categoryResponse;
    }

    public static Category toEntity(CategoryRequest categoryRequest) {
        if(categoryRequest == null) return null;
        Category category = new Category();
        category.setName(categoryRequest.getName());
        category.setDescription(categoryRequest.getDescription());

        return category;
    }

}
