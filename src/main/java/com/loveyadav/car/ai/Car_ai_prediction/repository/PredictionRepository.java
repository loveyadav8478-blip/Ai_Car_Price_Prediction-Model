package com.loveyadav.car.ai.Car_ai_prediction.repository;

import com.loveyadav.car.ai.Car_ai_prediction.entity.PredictionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface PredictionRepository extends JpaRepository<PredictionLog, Long> {
    List<PredictionLog> findByUsernameOrderByCreatedAtDesc(String username);
}