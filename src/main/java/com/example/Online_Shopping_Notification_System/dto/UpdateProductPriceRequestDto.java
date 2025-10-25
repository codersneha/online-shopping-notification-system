package com.example.Online_Shopping_Notification_System.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateProductPriceRequestDto {
    private int id;
    private double newPrice;
}
