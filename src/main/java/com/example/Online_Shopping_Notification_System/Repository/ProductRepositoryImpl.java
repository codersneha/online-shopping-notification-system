package com.example.Online_Shopping_Notification_System.Repository;

import com.example.Online_Shopping_Notification_System.exception.ProductNotFoundException;
import com.example.Online_Shopping_Notification_System.model.CategoryType;
import com.example.Online_Shopping_Notification_System.model.Product;
import org.springframework.stereotype.Repository;

import javax.security.auth.login.AccountNotFoundException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepositoryImpl implements IProductRepository {

    private final List<Product> productList = new ArrayList<>();

    @Override
    public void save(Product product) {
        productList.add(product);
    }

    @Override
    public Product getById(int id) throws ProductNotFoundException {
        for (Product product : productList) {
            if (product.getId() == id) {
                return product;
            }
        }
        throw new ProductNotFoundException(id);
    }

    @Override
    public List<Product> getAll() {
        return productList;
    }

    @Override
    public List<Product> getProductsByCategory(CategoryType categoryType) {
        List<Product> categoryProducts = new ArrayList<>();
        for(Product product: productList){
            if (product.getCategory() == categoryType){
                categoryProducts.add(product);
            }
        }
        return categoryProducts;
    }


}
