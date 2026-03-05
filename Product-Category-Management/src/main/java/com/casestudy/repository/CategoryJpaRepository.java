package com.casestudy.repository;

import com.casestudy.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryJpaRepository extends JpaRepository<Category,Integer> {
}
