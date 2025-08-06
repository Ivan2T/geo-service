package com.social.network.geo_service.service.impl;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.service.GeoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;

class CityServiceImplTest {

    private GeoService geoService;
    private CityServiceImpl service;

    @BeforeEach
    void setUp() {
        geoService = mock(GeoService.class);
        service = new CityServiceImpl(geoService);
    }

    @Test
    void getCitiesByCountryId_shouldReturnFluxOfCities() {
        UUID countryId = UUID.randomUUID();
        CityDto city = new CityDto(UUID.randomUUID(), "Moscow", false, countryId);
        when(geoService.getCitiesByCountryId(countryId)).thenReturn(Flux.just(city));

        StepVerifier.create(service.getCitiesByCountryId(countryId))
                .expectNext(city)
                .verifyComplete();
    }

    @Test
    void getCitiesByCountryId_shouldReturnEmptyFlux() {
        UUID countryId = UUID.randomUUID();
        when(geoService.getCitiesByCountryId(countryId)).thenReturn(Flux.empty());

        StepVerifier.create(service.getCitiesByCountryId(countryId))
                .expectNextCount(0)
                .verifyComplete();
    }
}