package com.casestudy.service;

import com.casestudy.entity.Product;

import java.util.List;

public interface ProductService {

    Product addProduct(Product product, int cid);

    List<Product> getAllProducts();

    Product getProductById(int id);

    Product updateProduct(int id, Product product);

    void deleteProduct(int id);

    List<Product> getProductsByCategory(int cid);

    List<Product> searchByName(String name);
}
