package com.loveyadav.car.ai.Car_ai_prediction.ai;

import org.springframework.stereotype.Component;

@Component
public class FeatureEncoder {

    public int encodeFuel(String fuel){
        return switch (fuel.toLowerCase()){
            case "petrol" -> 1;
            case "diesel" -> 2;
            default -> 0;
        };
    }

    public int encodeTransmission(String t){
        return t.equalsIgnoreCase("automatic") ? 1 : 0;
    }

    public int encodeCategory(String category){
        return switch (category.toLowerCase()){
            case "sedan" -> 1;
            case "suv" -> 2;
            case "hatchback" -> 3;
            default -> 0;
        };
    }

}
