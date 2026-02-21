package com.loveyadav.car.ai.Car_ai_prediction.controller;

import com.loveyadav.car.ai.Car_ai_prediction.dto.CarRequest;
import com.loveyadav.car.ai.Car_ai_prediction.dto.CarResponse;
import com.loveyadav.car.ai.Car_ai_prediction.service.CarService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping("/predict")
    public CarResponse predict(@Valid @RequestBody CarRequest req){
        return carService.getPrice(req);
    }
}
