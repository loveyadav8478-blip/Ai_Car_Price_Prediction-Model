package com.loveyadav.car.ai.Car_ai_prediction.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum FuelType {
    PETROL,
    DIESEL,
    CNG,
    LPG,
    ELECTRIC;

    @JsonCreator
    public static FuelType from(String value){
        return FuelType.valueOf(value.toUpperCase());
    }
}
