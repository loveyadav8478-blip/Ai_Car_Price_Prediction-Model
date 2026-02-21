package com.loveyadav.car.ai.Car_ai_prediction.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AiClient {

    private final WebClient webClient =
            WebClient.create("http://localhost:5000");

    public Double predict(Object body){
        return webClient.post()
                .uri("/predict")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Double.class)
                .block();
    }
}
