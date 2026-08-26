package com.devskillslearning.service;


import com.devskillslearning.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface CategoryService {
    Page<Category> getAllCategories(int page, int limit);

    Category createCategory(Category category);

    Category getCategoryById(Long categoryId);

    void deleteCategory(Long categoryId);

    Category updateCategory(Long categoryId, Category category);
}
