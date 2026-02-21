package com.loveyadav.car.ai.Car_ai_prediction.controller;

import com.loveyadav.car.ai.Car_ai_prediction.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController {

    @GetMapping("health-check")
    public String health(){
        return "Health is OK :)";
    }

}
