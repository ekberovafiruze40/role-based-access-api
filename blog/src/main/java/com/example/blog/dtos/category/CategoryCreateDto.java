package com.example.blog.dtos.category;

import com.example.blog.models.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryCreateDto {
    private String name;

    public Category findByNameIgnoreCase(String name) {
        return null;
    }
}
