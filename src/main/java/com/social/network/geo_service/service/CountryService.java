package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.CountryDto;
import reactor.core.publisher.Flux;

public interface CountryService {
    Flux<CountryDto> getAllCountries();
}