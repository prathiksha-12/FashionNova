package com.fashionstore.dao;

import com.fashionstore.model.Product;
import java.util.List;

public interface ProductDao {

    // Add product
    int addProduct(Product product);

    // Get product by id
    Product getProductById(int id);

    // Get all products
    List<Product> getAllProducts();

    // Get products by category
    List<Product> getProductsByCategory(int categoryId);
    List<Product> searchProducts(String keyword);
    // Update product
    int updateProduct(Product product);

    // Delete product
    int deleteProduct(int id);
}