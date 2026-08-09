package com.ecommerce.product.controller;

import com.ecommerce.product.dto.CategoryDto;
import com.ecommerce.product.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;


    @GetMapping("/test")
    public String testData(){
        return "Hello CategoryController.....";
    }
    @PostMapping
    ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto) {
        return ResponseEntity.ok().body(categoryService.createCategory(categoryDto));
    }
    @GetMapping
    ResponseEntity<List<CategoryDto>> getAllCategory() {
        return ResponseEntity.ok().body(categoryService.getAllCategories());
    }
    @GetMapping("/{id}")
    ResponseEntity<CategoryDto> getCategory(@PathVariable("id") Long categoryId) {
        return ResponseEntity.ok().body(categoryService.getCategory(categoryId));
    }
    @PutMapping("/{id}")
    ResponseEntity<CategoryDto> updateCategory(@PathVariable("id") Long categoryId,@RequestBody CategoryDto categoryDto) {
        return ResponseEntity.ok().body(categoryService.updateCategory(categoryId,categoryDto));
    }
    @DeleteMapping("/{id}")
    ResponseEntity<String> deleteCategory(@PathVariable("id") Long categoryId) {
        categoryService.deleteCategory(categoryId);
        return ResponseEntity.ok().body("Category successfully deleted");
    }

}
