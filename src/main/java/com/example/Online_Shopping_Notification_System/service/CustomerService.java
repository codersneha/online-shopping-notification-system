package com.example.Online_Shopping_Notification_System.service;

import com.example.Online_Shopping_Notification_System.Repository.ICustomerRepository;
import com.example.Online_Shopping_Notification_System.Repository.IProductRepository;
import com.example.Online_Shopping_Notification_System.dto.CreateCustomerRequestDto;
import com.example.Online_Shopping_Notification_System.exception.CustomerNotFoundException;
import com.example.Online_Shopping_Notification_System.model.CategoryType;
import com.example.Online_Shopping_Notification_System.model.Customer;
import com.example.Online_Shopping_Notification_System.model.IObservable;
import com.example.Online_Shopping_Notification_System.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final ICustomerRepository customerRepository;
    private final IProductRepository productRepository;
    private final INotificationService notificationService;
    private static int id = 1;

    public Customer createCustomer(CreateCustomerRequestDto request) {
        Customer customer = Customer.builder()
                .id(id++)
                .name(request.getName())
                .email(request.getEmail())
                .notification(notificationService)
                .build();

        customerRepository.save(customer);
        return customer;
    }

    public Customer getCustomer(int id) throws CustomerNotFoundException {
        return customerRepository.getById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.getAll();
    }

    public void subscribeToCategory(int customerId, CategoryType categoryType) {
        final Customer customer = customerRepository.getById(customerId);
        List<Product> products = productRepository.getProductsByCategory(categoryType);
        for (Product product: products) {
            product.addObserver(customer);
        }
    }

    public void unsubscribeToCategory(int customerId, CategoryType categoryType){
        final Customer customer = customerRepository.getById(customerId);
        List<Product> products = productRepository.getProductsByCategory(categoryType);
        for (Product product: products) {
            product.removeObserver(customer);
        }
    }
}
