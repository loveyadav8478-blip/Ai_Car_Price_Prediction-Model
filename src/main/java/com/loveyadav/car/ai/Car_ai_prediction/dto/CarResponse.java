package com.loveyadav.car.ai.Car_ai_prediction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CarResponse {
    private double predictedPrice;
    private String currency;
}

