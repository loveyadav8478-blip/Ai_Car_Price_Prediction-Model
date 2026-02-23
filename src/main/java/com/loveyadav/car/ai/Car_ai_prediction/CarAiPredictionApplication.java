package com.loveyadav.car.ai.Car_ai_prediction;

import com.loveyadav.car.ai.Car_ai_prediction.config.JwtFilter;
import com.loveyadav.car.ai.Car_ai_prediction.config.JwtUtils;
import com.loveyadav.car.ai.Car_ai_prediction.entity.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class CarAiPredictionApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarAiPredictionApplication.class, args);
	}
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


}
