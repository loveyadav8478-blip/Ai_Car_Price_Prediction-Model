package com.loveyadav.car.ai.Car_ai_prediction.controller;

import com.loveyadav.car.ai.Car_ai_prediction.CarAiPredictionApplication;
import com.loveyadav.car.ai.Car_ai_prediction.dto.PredictionHistoryResponse;
import com.loveyadav.car.ai.Car_ai_prediction.entity.User;
import com.loveyadav.car.ai.Car_ai_prediction.repository.PredictionRepository;
import com.loveyadav.car.ai.Car_ai_prediction.repository.UserRepository;
import com.loveyadav.car.ai.Car_ai_prediction.service.PredictionLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository service;
    private final PredictionLogService predictionLogService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all-user")
    public List<User> getAll(){
        return service.findAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user-history")
    public List<PredictionHistoryResponse> history(){
        String name = SecurityContextHolder.getContext().getAuthentication().getName();
        List<PredictionHistoryResponse> userHistory = predictionLogService.getUserHistory(name)
                .stream()
                .map(p -> new PredictionHistoryResponse(
                        p.getCompany(),
                        p.getPredictedPrice(),
                        p.getCurrency(),
                        p.getModelVersion(),
                        p.getCreatedAt()
                )).toList();
        return userHistory;
    }

}
