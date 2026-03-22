package com.SpringBootMVC.fintrack.service;

import com.SpringBootMVC.fintrack.entity.Category;

public interface CategoryService {
    Category findCategoryByName(String name);
    Category findCategoryById(int id);
}
