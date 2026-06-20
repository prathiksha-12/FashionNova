package com.fashionstore.dao;

import com.fashionstore.model.Category;
import java.util.List;

public interface CategoryDao {

    int addCategory(Category category);

    Category getCategoryById(int id);

    List<Category> getAllCategories();

    int updateCategory(Category category);

    int deleteCategory(int id);
}