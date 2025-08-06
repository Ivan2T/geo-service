package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.CountryDto;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

class CountryServiceTest {

    private final CountryService countryService = () -> Flux.just(new CountryDto());

    @Test
    void testGetAllCountries() {
        StepVerifier.create(countryService.getAllCountries())
                .expectNextCount(1)
                .verifyComplete();
    }
}