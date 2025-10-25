package com.example.Online_Shopping_Notification_System.Repository;

import com.example.Online_Shopping_Notification_System.exception.CustomerNotFoundException;
import com.example.Online_Shopping_Notification_System.exception.ProductNotFoundException;
import com.example.Online_Shopping_Notification_System.model.Customer;
import com.example.Online_Shopping_Notification_System.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepositoryImpl implements ICustomerRepository{

    private final List<Customer> customerList = new ArrayList<>();

    @Override
    public void save(Customer customer) {
        customerList.add(customer);
    }

    @Override
    public Customer getById(int id) throws CustomerNotFoundException {
        for (Customer customer : customerList) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        throw new CustomerNotFoundException(id);
    }

    @Override
    public List<Customer> getAll() {
        return customerList;
    }
}
