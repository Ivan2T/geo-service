package com.social.network.geo_service.service.impl;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.UUID;

class GeoServiceImplTest {

    private GeoServiceImpl geoService;

    @BeforeEach
    void setUp() {
        geoService = new GeoServiceImpl();
    }

    @Test
    void loadData_shouldPopulateStorage() {
        Flux<CountryDto> countries = geoService.getAllCountries();

        StepVerifier.create(countries)
                .expectNextMatches(c -> c.getTitle().equals("Russia"))
                .verifyComplete();
    }

    @Test
    void getCitiesByCountryId_shouldReturnCities() {
        UUID countryId = geoService.getAllCountries().blockFirst().getId();

        StepVerifier.create(geoService.getCitiesByCountryId(countryId))
                .expectNextMatches(city -> city.getTitle().equals("Moscow") || city.getTitle().equals("Saint Petersburg"))
                .expectNextCount(1) // всего 2 города
                .verifyComplete();
    }
}