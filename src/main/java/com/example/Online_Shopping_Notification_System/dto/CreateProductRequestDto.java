package com.example.Online_Shopping_Notification_System.dto;

import com.example.Online_Shopping_Notification_System.model.CategoryType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateProductRequestDto {
    private CategoryType category;
    private String name;
    private double price;
}
