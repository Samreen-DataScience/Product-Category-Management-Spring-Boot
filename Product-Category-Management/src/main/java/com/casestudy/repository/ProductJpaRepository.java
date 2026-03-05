package com.casestudy.repository;

import com.casestudy.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductJpaRepository extends JpaRepository<Product,Integer> {
    List<Product> findByCategory_cid(int id);

    List<Product> findBypname(String name);
}
