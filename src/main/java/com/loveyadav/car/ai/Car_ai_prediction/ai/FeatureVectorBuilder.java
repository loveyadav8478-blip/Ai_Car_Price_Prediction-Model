package com.loveyadav.car.ai.Car_ai_prediction.ai;

import com.loveyadav.car.ai.Car_ai_prediction.dto.CarRequest;
import org.springframework.stereotype.Component;

@Component
public class FeatureVectorBuilder {

    private final FeatureEncoder encoder;

    public FeatureVectorBuilder(FeatureEncoder encoder){
        this.encoder = encoder;
    }

    public double[] build(CarRequest req){

        int fuel = encoder.encodeFuel(String.valueOf(req.getFuel()));
        int transmission = encoder.encodeTransmission(String.valueOf(req.getTransmission()));
        int category = encoder.encodeCategory(String.valueOf(req.getCategory()));

        return new double[]{
                req.getYear(),
                req.getKmDriven(),
                fuel,
                transmission,
                category
        };
    }
}
