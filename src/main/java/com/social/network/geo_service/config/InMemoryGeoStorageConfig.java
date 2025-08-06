package com.social.network.geo_service.config;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Configuration
public class InMemoryGeoStorageConfig {

    @Bean
    public Map<UUID, CountryDto> countryStorage() {
        return new HashMap<>();
    }

    @Bean
    public Map<UUID, CityDto> cityStorage() {
        return new HashMap<>();
    }
}