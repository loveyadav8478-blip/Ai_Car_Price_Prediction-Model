package com.loveyadav.car.ai.Car_ai_prediction.controller;

import com.loveyadav.car.ai.Car_ai_prediction.config.JwtUtils;
import com.loveyadav.car.ai.Car_ai_prediction.dto.AuthResponse;
import com.loveyadav.car.ai.Car_ai_prediction.dto.LoginRequest;
import com.loveyadav.car.ai.Car_ai_prediction.dto.SignupRequest;
import com.loveyadav.car.ai.Car_ai_prediction.entity.User;
import com.loveyadav.car.ai.Car_ai_prediction.repository.UserRepository;
import com.loveyadav.car.ai.Car_ai_prediction.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtil;
    private final UserRepository repo;

    public AuthController(UserService userService, JwtUtils jwtUtil, UserRepository repo) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.repo = repo;
    }

    @PostMapping("/signup")
    public String signUp(@RequestBody SignupRequest req){
        userService.signup(req);
        return "User successfully signup";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req){
        return userService.login(req);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody String refreshToken){
        String username = jwtUtil.extractUsername(refreshToken);
        User user = repo.findByUsername(username).orElseThrow();
        String newAccess = jwtUtil.generateAccessToken(
                username,
                user.getRoles()
        );
        return new AuthResponse(newAccess, refreshToken);
    }

}
