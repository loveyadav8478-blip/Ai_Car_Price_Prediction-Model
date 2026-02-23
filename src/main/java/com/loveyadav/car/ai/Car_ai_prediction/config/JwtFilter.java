package com.loveyadav.car.ai.Car_ai_prediction.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtils jwtUtil;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest req){
        return false;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws ServletException, IOException {
        String header = req.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")){
            String token = header.substring(7).trim();
            if(jwtUtil.validateToken(token)){
                String username = jwtUtil.extractUsername(token);
                String role = jwtUtil.extractRole(token);
                String authority = role != null && role.startsWith("ROLE_") ? role : "ROLE_" + role;
                var auth = new UsernamePasswordAuthenticationToken(username,null, List.of(new SimpleGrantedAuthority(authority)));
                SecurityContextHolder.getContext().setAuthentication(auth);
                System.out.println("AUTHORITY SET = " + authority); // DEBUG
            }
        }
        chain.doFilter(req,res);
    }
}
