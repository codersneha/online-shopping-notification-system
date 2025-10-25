package com.example.Online_Shopping_Notification_System.Repository;

import com.example.Online_Shopping_Notification_System.exception.CustomerNotFoundException;
import com.example.Online_Shopping_Notification_System.exception.ProductNotFoundException;
import com.example.Online_Shopping_Notification_System.model.Customer;
import com.example.Online_Shopping_Notification_System.model.Product;

import java.util.List;

public interface ICustomerRepository {
    void save(Customer customer);
    Customer getById(int id) throws CustomerNotFoundException;
    List<Customer> getAll();
}
