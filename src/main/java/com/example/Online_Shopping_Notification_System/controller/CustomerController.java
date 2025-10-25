package com.example.Online_Shopping_Notification_System.controller;


import com.example.Online_Shopping_Notification_System.dto.CreateCustomerRequestDto;
import com.example.Online_Shopping_Notification_System.dto.SubscribeToCategoryRequestDto;
import com.example.Online_Shopping_Notification_System.exception.CustomerNotFoundException;
import com.example.Online_Shopping_Notification_System.model.Customer;
import com.example.Online_Shopping_Notification_System.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody CreateCustomerRequestDto createCustomerRequestDto) {
        return ResponseEntity.ok(customerService.createCustomer(createCustomerRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerbyId(@PathVariable int id) throws CustomerNotFoundException {
        return ResponseEntity.ok(customerService.getCustomer(id));
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @PostMapping("/subscribe")
    public ResponseEntity<String> subscribeToCategory(@RequestBody SubscribeToCategoryRequestDto subscribeToCategoryRequestDto){
        customerService.subscribeToCategory(subscribeToCategoryRequestDto.getCustomerId(), subscribeToCategoryRequestDto.getCategory());
        return ResponseEntity.ok("subscribed");
    }

    @PostMapping("/unsubscribe")
    public ResponseEntity<String> unsubscribeToCategory(@RequestBody SubscribeToCategoryRequestDto subscribeToCategoryRequestDto){
        customerService.unsubscribeToCategory(subscribeToCategoryRequestDto.getCustomerId(), subscribeToCategoryRequestDto.getCategory());
        return ResponseEntity.ok("unsubscribed");
    }
}
