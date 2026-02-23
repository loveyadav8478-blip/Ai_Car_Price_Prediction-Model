package com.loveyadav.car.ai.Car_ai_prediction.dto;

import com.loveyadav.car.ai.Car_ai_prediction.enums.CarCategory;
import com.loveyadav.car.ai.Car_ai_prediction.enums.FuelType;
import com.loveyadav.car.ai.Car_ai_prediction.enums.TransmissionType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CarRequest {
    @NotBlank
    private String company;

    @NotNull
    @Min(2000)
    private Integer year;

    @NotNull
    @Positive
    private Integer kmDriven;

    @NotNull
    private FuelType fuel;

    @NotNull
    private TransmissionType transmission;

    private CarCategory category;
}


