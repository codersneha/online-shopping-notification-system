package com.example.Online_Shopping_Notification_System.Repository;

import com.example.Online_Shopping_Notification_System.exception.ProductNotFoundException;
import com.example.Online_Shopping_Notification_System.model.CategoryType;
import com.example.Online_Shopping_Notification_System.model.Product;

import java.util.List;
import java.util.Optional;

public interface IProductRepository {
    void save(Product product);
    Product getById(int id) throws ProductNotFoundException;
    List<Product> getAll();
    List<Product> getProductsByCategory(CategoryType categoryType);
}
