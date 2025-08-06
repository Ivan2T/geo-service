package com.social.network.geo_service.controller;

import com.social.network.geo_service.entity.City;
import com.social.network.geo_service.service.AdminService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/cities")
    public ResponseEntity<?> getCities() {
        try {
            List<City> cities = adminService.getCitiesFromHH();
            return ResponseEntity.ok(cities);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка при получении данных городов: " + e.getMessage());
        }
    }
}