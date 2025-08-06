package com.social.network.geo_service.service;

import com.social.network.geo_service.entity.City;
import com.social.network.geo_service.entity.Area;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final RestTemplate restTemplate;

    public AdminService(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }

    @Cacheable("cities")
    public List<City> getCitiesFromHH() {
        String apiUrl = "https://api.hh.ru/areas";
        ResponseEntity<List<Area>> response = restTemplate.exchange(
                apiUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Area>>() {}
        );

        return response.getBody().stream()
                .flatMap(area -> area.getCities().stream())
                .collect(Collectors.toList());
    }
}