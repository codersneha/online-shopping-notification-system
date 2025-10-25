package com.example.Online_Shopping_Notification_System.controller;

import com.example.Online_Shopping_Notification_System.dto.CreateProductRequestDto;
import com.example.Online_Shopping_Notification_System.dto.UpdateProductPriceRequestDto;
import com.example.Online_Shopping_Notification_System.model.Product;

import com.example.Online_Shopping_Notification_System.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody CreateProductRequestDto createProductRequestDto) {
        return ResponseEntity.ok(productService.createProduct(createProductRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Product> updatePrice(@PathVariable int id, @RequestBody UpdateProductPriceRequestDto updateProductPriceRequestDto) {
        return ResponseEntity.ok(productService.updateProductPrice(id, updateProductPriceRequestDto.getNewPrice()));
    }
}
