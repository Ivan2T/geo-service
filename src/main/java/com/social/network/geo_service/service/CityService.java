package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.CityDto;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface CityService {
    Flux<CityDto> getCitiesByCountryId(UUID countryId);
}