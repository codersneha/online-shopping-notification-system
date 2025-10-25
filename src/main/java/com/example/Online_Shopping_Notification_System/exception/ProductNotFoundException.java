package com.example.Online_Shopping_Notification_System.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(int id) { super("Product not found with id: " + id); }
}
