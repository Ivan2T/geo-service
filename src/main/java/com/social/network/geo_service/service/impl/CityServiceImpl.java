package com.social.network.geo_service.service.impl;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.service.CityService;
import com.social.network.geo_service.service.GeoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final GeoService geoService;

    @Override
    public Flux<CityDto> getCitiesByCountryId(UUID countryId) {
        if (countryId == null) {
            return Flux.error(new IllegalArgumentException("Country ID must not be null"));
        }
        return geoService.getCitiesByCountryId(countryId);
    }
}