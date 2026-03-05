package com.casestudy.controller;

import com.casestudy.entity.Category;
import com.casestudy.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }
    @PostMapping("/add")
    public Category add(@RequestBody Category category){
        return service.addCategory(category);
    }
    @GetMapping("/all")
    public List<Category> all(){
        return service.getAllCategories();
    }
    @GetMapping("/{id}")
    public Category get(@PathVariable int id){
        return service.getCategoryById(id);
    }
    @PutMapping("/update/{id}")
    public Category update(@PathVariable int id,@RequestBody Category category){
        return service.updateCategory(id, category);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.deleteCategory(id);
        return "Category deleted";
    }

}
