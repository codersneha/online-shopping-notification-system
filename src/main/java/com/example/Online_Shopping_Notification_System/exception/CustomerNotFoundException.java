package com.example.Online_Shopping_Notification_System.exception;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(int id) { super("Customer not found with id: " + id); }
}
