package com.casestudy.service;

import com.casestudy.entity.Category;
import com.casestudy.exception.CategoryNotFoundException;
import com.casestudy.repository.CategoryJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ICategoryService implements CategoryService {
    private final CategoryJpaRepository jpa;


    public ICategoryService(CategoryJpaRepository jpa) {
        this.jpa = jpa;
    }


    @Override
    public Category addCategory(Category category) {
        return jpa.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return jpa.findAll();
    }

    @Override
    public Category getCategoryById(int id) {
        return jpa.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found"));
    }

    @Override
    public Category updateCategory(int id, Category category) {
        Category cat = getCategoryById(id);
        if(cat != null){
            if(category.getCid() != 0){
                cat.setCid(category.getCid());
            }
            if(category.getCname() != null){
                cat.setCname(category.getCname());
            }
            if(category.getDes() != null){
                cat.setDes(category.getDes());
            }
            if(category.getProduct() != null){
                cat.setProduct(category.getProduct());
            }
        }else{
            throw new CategoryNotFoundException("Category not found exception");
        }
        return cat;
    }

    @Override
    public void deleteCategory(int id) {
        Category catid = getCategoryById(id);
        jpa.delete(catid);
    }
}
