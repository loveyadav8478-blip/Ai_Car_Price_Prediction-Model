package com.loveyadav.car.ai.Car_ai_prediction.ai;

import com.loveyadav.car.ai.Car_ai_prediction.client.PythonModelClient;
import com.loveyadav.car.ai.Car_ai_prediction.dto.CarRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class AiPredictionService {
    private final FeatureVectorBuilder vectorBuilder;


    private final PythonModelClient client;

    public AiPredictionService(FeatureVectorBuilder vectorBuilder, PythonModelClient client) {
        this.vectorBuilder = vectorBuilder;
        this.client = client;
    }

    public double predict(@Valid CarRequest req){
        return client.predict(req);
    }

}
