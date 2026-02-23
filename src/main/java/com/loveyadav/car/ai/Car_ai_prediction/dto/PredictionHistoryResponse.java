package com.loveyadav.car.ai.Car_ai_prediction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class PredictionHistoryResponse {
    private String company;
    private Double predictedPrice;
    private String currency;
    private String modelVersion;
    private LocalDateTime createdAt;
}
