package com.example.blog.services;

import com.example.blog.dtos.category.CategoryCreateDto;
import com.example.blog.dtos.category.CategoryDto;
import com.example.blog.dtos.category.CategoryUpdateDto;
import com.example.blog.payloads.ApiResponse;

import java.util.List;

public interface CategoryService {
    List<CategoryDto> getAll();

    ApiResponse createCategory(CategoryCreateDto categoryCreateDto);

    CategoryUpdateDto getUpdateCategory(Long id);

    ApiResponse updateCategory(Long id, CategoryUpdateDto categoryUpdateDto);
}
