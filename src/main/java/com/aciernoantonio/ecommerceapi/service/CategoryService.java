package com.aciernoantonio.ecommerceapi.service;

import com.aciernoantonio.ecommerceapi.dto.request.CategoryRequest;
import com.aciernoantonio.ecommerceapi.dto.response.CategoryResponse;
import com.aciernoantonio.ecommerceapi.entity.Category;
import com.aciernoantonio.ecommerceapi.exception.CategoryNotFoundException;
import com.aciernoantonio.ecommerceapi.mapper.CategoryMapper;
import com.aciernoantonio.ecommerceapi.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(CategoryMapper::toDTO)
                .toList();
    }

    public CategoryResponse getCategoryById(Long id) {
        return CategoryMapper.toDTO(categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found")));
    }

    public CategoryResponse saveCategory(CategoryRequest categoryRequest) {
        Category category = CategoryMapper.toEntity(categoryRequest);
        return CategoryMapper.toDTO(categoryRepository.save(category));
    }

    public CategoryResponse updateCategory(Long id, CategoryRequest categoryRequest) {
        Category existingCategory = categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        Category category = CategoryMapper.toEntity(categoryRequest);
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());
        return CategoryMapper.toDTO(categoryRepository.save(existingCategory));
    }

    public void deleteCategory(Long id) {
        if(!categoryRepository.existsById(id)) {
            throw new CategoryNotFoundException("Category not found");
        }

        categoryRepository.deleteById(id);
    }

}
