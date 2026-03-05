package com.casestudy.service;

import com.casestudy.entity.Category;
import com.casestudy.entity.Product;
import com.casestudy.exception.CategoryNotFoundException;
import com.casestudy.exception.ProductNotFoundException;
import com.casestudy.repository.CategoryJpaRepository;
import com.casestudy.repository.ProductJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IProductService implements ProductService{
    private final ProductJpaRepository pjpa;
    private final CategoryJpaRepository cjpa;

    public IProductService(ProductJpaRepository pjpa, CategoryJpaRepository cjpa) {
        this.pjpa = pjpa;
        this.cjpa = cjpa;
    }
    public Product addProduct(Product product,int cid){
        Category c = cjpa.findById(cid).orElseThrow(() -> new CategoryNotFoundException("Category not found Exception"));
        product.setCategory(c);
        return pjpa.save(product);
    }
    public List<Product> getAllProducts(){
        return pjpa.findAll();
    }
    public Product getProductById(int id){
        return pjpa.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found Exception"));
    }
    public Product updateProduct(int id,Product product){
        Product p = getProductById(id);
        p.setPname(product.getPname());
        p.setPrice(product.getPrice());
        return pjpa.save(p);
    }
    public void deleteProduct(int id){
        Product p = getProductById(id);
        pjpa.delete(p);
    }
    public List<Product> getProductsByCategory(int id){
        return pjpa.findByCategory_cid(id);
    }
    public List<Product> searchByName(String name){
        return pjpa.findBypname(name);
    }
}
