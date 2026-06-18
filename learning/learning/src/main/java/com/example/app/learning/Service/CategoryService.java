package com.example.app.learning.Service;

import java.util.List;
import java.util.Optional;

import com.example.app.learning.Entity.Category;

public interface CategoryService {

    Category createCategory(Category category);

    List<Category> getAllCategories();

    Optional<Category> getCategoryById(Long id);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);

}