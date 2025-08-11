package com.example.blog.services.impls;

import com.example.blog.dtos.category.CategoryCreateDto;
import com.example.blog.dtos.category.CategoryDto;
import com.example.blog.dtos.category.CategoryUpdateDto;
import com.example.blog.exceptions.ResourceNotFoundException;
import com.example.blog.models.Category;
import com.example.blog.payloads.ApiResponse;
import com.example.blog.repositories.CategoryRepository;
import com.example.blog.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryDto> getAll() {

        List<Category> categoryList = categoryRepository.findAll();
        List<CategoryDto> categoryDtoList = categoryList.stream().map(c->new CategoryDto(c.getId(), c.getName())).collect(Collectors.toList());
        return categoryDtoList;
    }

    @Override
    public ApiResponse createCategory(CategoryCreateDto categoryCreateDto) {
        try {

            Category findCategory = categoryCreateDto.findByNameIgnoreCase(categoryCreateDto.getName());
            if (findCategory != null) {
                return new ApiResponse("Category alerady exit", false, HttpStatus.OK);

            }
            Category category = new Category();
            category.setName(categoryCreateDto.getName());
            categoryRepository.save(category);

            return new ApiResponse("Category created successfully.", true,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ApiResponse(e.getMessage(), false, HttpStatus.BAD_REQUEST);
        }
    }

    @Override
    public CategoryUpdateDto getUpdateCategory(Long id) {
        Category findCAtegory = categoryRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Category", "id", id));
        CategoryUpdateDto categoryUpdateDto = new CategoryUpdateDto();
        categoryUpdateDto.setName(findCAtegory.getName());
        return categoryUpdateDto;
    }

    @Override
    public ApiResponse updateCategory(Long id, CategoryUpdateDto categoryUpdateDto) {
        Category findCAtegory = categoryRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Category", "id", id));
        findCAtegory.setName(categoryUpdateDto.getName());
        categoryRepository.save(findCAtegory);
        return new ApiResponse("Category update successfully. ", true, HttpStatus.OK) ;
    }
}
