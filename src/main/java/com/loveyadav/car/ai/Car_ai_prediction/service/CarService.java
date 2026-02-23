package com.loveyadav.car.ai.Car_ai_prediction.service;

import com.loveyadav.car.ai.Car_ai_prediction.ai.AiPredictionService;
import com.loveyadav.car.ai.Car_ai_prediction.dto.CarRequest;
import com.loveyadav.car.ai.Car_ai_prediction.dto.CarResponse;
import com.loveyadav.car.ai.Car_ai_prediction.dto.PredictionHistoryResponse;
import com.loveyadav.car.ai.Car_ai_prediction.entity.User;
import com.loveyadav.car.ai.Car_ai_prediction.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class CarService {
    private final UserRepository repo;
    private final AiPredictionService ai;
    private final PredictionLogService logService;


    public List<User> getAll(){
        return repo.findAll();
    }

    public CarResponse getPrice(CarRequest req){
        log.info("Prediction request received: {}", req);
        double price = ai.predict(req);
        CarResponse res = new CarResponse(price, "INR");
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        logService.savePrediction(userName,req,res);
        return res;
    }
}
