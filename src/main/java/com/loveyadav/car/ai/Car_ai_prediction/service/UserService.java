package com.loveyadav.car.ai.Car_ai_prediction.service;

import com.loveyadav.car.ai.Car_ai_prediction.config.JwtUtils;
import com.loveyadav.car.ai.Car_ai_prediction.dto.AuthResponse;
import com.loveyadav.car.ai.Car_ai_prediction.dto.LoginRequest;
import com.loveyadav.car.ai.Car_ai_prediction.dto.SignupRequest;
import com.loveyadav.car.ai.Car_ai_prediction.entity.User;
import com.loveyadav.car.ai.Car_ai_prediction.repository.UserRepository;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtil;

    public UserService(UserRepository repo, PasswordEncoder passwordEncoder, JwtUtils jwtUtil) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public void signup(SignupRequest req){
        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRoles("ROLE_" + req.getRoles());
        repo.save(user);
    }

    public AuthResponse login(LoginRequest req){
        User user = repo.findByUsername(req.getUsername()).orElseThrow();
        if(passwordEncoder.matches(req.getUsername(), user.getPassword())){
            throw new RuntimeException("Invalid password");
        }
        String access = jwtUtil.generateAccessToken(
                user.getUsername(),
                user.getRoles()
        );
        String refresh = jwtUtil.generateRefreshToken(
                user.getUsername()
        );
        return new AuthResponse(access, refresh);
    }
}
