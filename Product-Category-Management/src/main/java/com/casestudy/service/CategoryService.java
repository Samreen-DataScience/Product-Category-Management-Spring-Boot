package com.casestudy.service;

import com.casestudy.entity.Category;

import java.util.List;

public interface CategoryService {
    Category addCategory(Category category);
    List<Category> getAllCategories();
    Category getCategoryById(int id);
    Category updateCategory(int id,Category category);
    void deleteCategory(int id);
}
