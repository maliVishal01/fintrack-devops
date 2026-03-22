package com.SpringBootMVC.fintrack.repository;

import com.SpringBootMVC.fintrack.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Category findByName(String category);
}
