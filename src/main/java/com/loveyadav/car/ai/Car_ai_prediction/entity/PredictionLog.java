package com.loveyadav.car.ai.Car_ai_prediction.entity;

import com.loveyadav.car.ai.Car_ai_prediction.enums.CarCategory;
import com.loveyadav.car.ai.Car_ai_prediction.enums.FuelType;
import com.loveyadav.car.ai.Car_ai_prediction.enums.TransmissionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "prediction_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PredictionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String company;
    private int year;
    private int kmDriven;

    @Enumerated(EnumType.STRING)
    private FuelType fuel;

    @Enumerated(EnumType.STRING)
    private TransmissionType transmission;

    @Enumerated(EnumType.STRING)
    private CarCategory category;

    private double predictedPrice;

    private String currency;

    private String modelVersion;

    private LocalDateTime createdAt;
}
