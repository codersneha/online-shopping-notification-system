package com.example.Online_Shopping_Notification_System.service;

import com.example.Online_Shopping_Notification_System.Repository.ICustomerRepository;
import com.example.Online_Shopping_Notification_System.Repository.IProductRepository;
import com.example.Online_Shopping_Notification_System.dto.CreateCustomerRequestDto;
import com.example.Online_Shopping_Notification_System.dto.CreateProductRequestDto;
import com.example.Online_Shopping_Notification_System.exception.CustomerNotFoundException;
import com.example.Online_Shopping_Notification_System.exception.ProductNotFoundException;
import com.example.Online_Shopping_Notification_System.model.Customer;
import com.example.Online_Shopping_Notification_System.model.IObservable;
import com.example.Online_Shopping_Notification_System.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final IProductRepository productRepository;

    private static int id = 1;

    public Product createProduct(CreateProductRequestDto request) {
        Product product = Product.builder()
                .id(id++)
                .name(request.getName())
                .category(request.getCategory())
                .price(request.getPrice())
                .build();

        productRepository.save(product);
        return product;
    }

    public Product getProduct(int id) throws ProductNotFoundException {
        return productRepository.getById(id);
    }

    public List<Product> getAllProducts() {
        return productRepository.getAll();
    }

    public Product updateProductPrice(int id, double price){
        Product product = productRepository.getById(id);
        product.updatePrice(price);
        return product;
    }


}
