


package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  @Autowired
  private CategoryRepo categoryRepo;

  @PostMapping
  public ResponseEntity<Category> addCategory(@RequestBody(required = false) Category category) {

    if (category == null || category.getCategoryName() == null
        || category.getCategoryName().trim().isEmpty()) {
      return ResponseEntity.badRequest().build();
    }

    Category saved = categoryService.addCategory(category);
    return new ResponseEntity<>(saved, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Category>> getAllCategories() {

    List<Category> categories = categoryService.getAllCategories();

    if (categories.isEmpty()) {
      return ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok(categories);
  }
  @GetMapping("/{id}")
  public ResponseEntity<Object> getCategoryById(@PathVariable Long id) {
    return ResponseEntity.ok(categoryService.getCategoryById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Object> updateCategory(
      @PathVariable Long id,
      @RequestBody Category category) {

    return ResponseEntity.ok(categoryService.updateCategory(id, category));
  }
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
    categoryService.deleteCategory(id);
    return ResponseEntity.noContent().build();
  }
  @GetMapping("/page/{page}/{size}")
  public Page<Category> getCategoriesByPage(
      @PathVariable int page,
      @PathVariable int size) {

    Pageable pageable = PageRequest.of(page, size);
    return categoryRepo.findAll(pageable);
  }
}
