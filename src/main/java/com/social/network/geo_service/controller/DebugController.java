package com.social.network.geo_service.controller;

import com.social.network.geo_service.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/debug")
@RequiredArgsConstructor
public class DebugController {

    private final JwtUtil jwtUtil;

    @GetMapping("/token")
    public String getToken(@RequestParam String email) {
        return jwtUtil.generateToken(email);
    }
}