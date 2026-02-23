package com.loveyadav.car.ai.Car_ai_prediction.controller;

import com.loveyadav.car.ai.Car_ai_prediction.enums.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/options")
public class OptionController {

    @GetMapping("/fuel")
    public FuelType[] fuel(){
        return FuelType.values();
    }

    @GetMapping("/transmission")
    public TransmissionType[] transmission(){
        return TransmissionType.values();
    }

    @GetMapping("/seller")
    public SellerType[] seller(){
        return SellerType.values();
    }

    @GetMapping("/owner")
    public OwnerType[] owner(){
        return OwnerType.values();
    }

    @GetMapping("/category")
    public CarCategory[] category(){
        return CarCategory.values();
    }

}
