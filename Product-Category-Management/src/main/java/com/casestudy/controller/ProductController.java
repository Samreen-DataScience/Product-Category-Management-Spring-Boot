package com.casestudy.controller;

import com.casestudy.entity.Product;
import com.casestudy.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }
//    add product to category
    @PostMapping("/add/{cid}")
    public Product product(@RequestBody Product product, @PathVariable int cid){
        return service.addProduct(product,cid);
    }
    @GetMapping("/all")
    public List<Product> all(){
        return service.getAllProducts();
    }
    @GetMapping("{id}")
    public Product get(@PathVariable int id){
        return service.getProductById(id);
    }
    @PutMapping("/update/{id}")
    public Product update(@PathVariable int id,@RequestBody Product product){
        return service.updateProduct(id,product);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.deleteProduct(id);
        return  "Product Deleted";
    }
//    View products under category
    @GetMapping("/category/{cid}")
    public List<Product> byCategory(@PathVariable int cid){
        return service.getProductsByCategory(cid);
    }
//    search product by name
    @GetMapping("/search/{name}")
    public List<Product> search(@PathVariable String name){
        return service.searchByName(name);
    }


}
