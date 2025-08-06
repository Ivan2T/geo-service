package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface GeoService {
    Mono<Void> loadData();

    Flux<CountryDto> getAllCountries();

    Flux<CityDto> getCitiesByCountryId(UUID countryId);
}