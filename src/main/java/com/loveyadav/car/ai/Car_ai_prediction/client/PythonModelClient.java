package com.loveyadav.car.ai.Car_ai_prediction.client;

import com.loveyadav.car.ai.Car_ai_prediction.dto.CarRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Service
@RestController
public class PythonModelClient {

    @GetMapping("/health")
    public String health(){
        return "AI Backend Running";
    }

    public double predict(@Valid CarRequest request) {
        return 350000 + (request.getYear() * 10)
                - (request.getKmDriven() * 0.2);
    }
}
