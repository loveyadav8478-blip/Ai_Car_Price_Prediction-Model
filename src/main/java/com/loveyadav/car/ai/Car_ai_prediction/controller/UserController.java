package com.loveyadav.car.ai.Car_ai_prediction.controller;

import com.loveyadav.car.ai.Car_ai_prediction.dto.PredictionHistoryResponse;
import com.loveyadav.car.ai.Car_ai_prediction.entity.PredictionLog;
import com.loveyadav.car.ai.Car_ai_prediction.entity.User;
import com.loveyadav.car.ai.Car_ai_prediction.repository.UserRepository;
import com.loveyadav.car.ai.Car_ai_prediction.service.PredictionLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/me")
public class UserController {
    




}
