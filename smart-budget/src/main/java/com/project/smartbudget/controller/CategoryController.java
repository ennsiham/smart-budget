package com.project.smartbudget.controller;

import com.project.smartbudget.dto.CategoryDto;
import com.project.smartbudget.dto.CategoryResponseDto;
import com.project.smartbudget.entities.Category;
import com.project.smartbudget.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @GetMapping
    public Page<CategoryResponseDto> getCategs(Pageable pageable){
        return categoryService.getAllCateg(pageable);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CategoryResponseDto createCateg(@RequestBody CategoryDto dto){
        return categoryService.createCategory(dto);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public CategoryResponseDto updateCateg(@RequestBody CategoryDto dto, @PathVariable Long id){
        return categoryService.updateCategory(dto, id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCateg(@PathVariable  Long id){
         categoryService.deleteCateg(id);
    }
}
