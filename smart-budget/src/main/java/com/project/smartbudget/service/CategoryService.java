package com.project.smartbudget.service;

import com.project.smartbudget.dto.CategoryDto;
import com.project.smartbudget.dto.CategoryResponseDto;
import com.project.smartbudget.entities.Category;
import com.project.smartbudget.mapper.CategoryMapper;
import com.project.smartbudget.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryMapper categoryMapper;

    @Autowired
    CategoryRepository categoryRepository;

    public Page<CategoryResponseDto> getAllCateg(Pageable pageable){
        Page<Category> categories = categoryRepository.findAll(pageable);
        return categories.map(
                categoryMapper::toDto
        );
    }

    public CategoryResponseDto createCategory(CategoryDto dto){
        Category category = categoryMapper.toEntity(dto);

        category = categoryRepository.save(category);
        return categoryMapper.toDto(category);
    }

    public CategoryResponseDto updateCategory(CategoryDto dto, Long id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("category not found"));

        categoryMapper.updateCategoryFromDto(dto, category);

        category = categoryRepository.save(category);

        return categoryMapper.toDto(category);
    }

    public void deleteCateg(Long id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("category not found"));
        categoryRepository.delete(category);

    }


}
