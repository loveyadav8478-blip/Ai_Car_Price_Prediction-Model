package com.loveyadav.car.ai.Car_ai_prediction.service;

import com.loveyadav.car.ai.Car_ai_prediction.dto.CarRequest;
import com.loveyadav.car.ai.Car_ai_prediction.dto.CarResponse;
import com.loveyadav.car.ai.Car_ai_prediction.entity.PredictionLog;
import com.loveyadav.car.ai.Car_ai_prediction.repository.PredictionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PredictionLogService {

    private final PredictionRepository repo;

    public void savePrediction(String username, CarRequest req, CarResponse res){
        PredictionLog log = PredictionLog.builder()
                .username(username)
                .company(req.getCompany())
                .year(req.getYear())
                .kmDriven(req.getKmDriven())
                .fuel(req.getFuel())
                .transmission(req.getTransmission())
                .category(req.getCategory())
                .predictedPrice(res.getPredictedPrice())
                .currency(res.getCurrency())
                .modelVersion("v1")
                .createdAt(LocalDateTime.now())
                .build();
        repo.save(log);
    }

    public List<PredictionLog> getUserHistory(String userName){
        return repo.findByUsernameOrderByCreatedAtDesc(userName);
    }
}
