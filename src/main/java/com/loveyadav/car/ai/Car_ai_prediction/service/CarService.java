package com.loveyadav.car.ai.Car_ai_prediction.service;

//import com.loveyadav.car.ai.Car_ai_prediction.client.AiClient;
import com.loveyadav.car.ai.Car_ai_prediction.ai.AiPredictionService;
import com.loveyadav.car.ai.Car_ai_prediction.dto.CarRequest;
import com.loveyadav.car.ai.Car_ai_prediction.dto.CarResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.*;

@Slf4j
@Service
public class CarService {
    private final AiPredictionService ai;

    public CarService(AiPredictionService ai) {
        this.ai = ai;
    }

    public CarResponse getPrice(CarRequest req){
        log.info("Prediction request received: {}", req);
        double price = ai.predict(req);
        log.info("Predicted price: {}", price);
        return new CarResponse(price,"INR");
    }

}
