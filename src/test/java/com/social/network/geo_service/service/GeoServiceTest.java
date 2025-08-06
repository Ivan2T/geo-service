package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import com.social.network.geo_service.service.impl.GeoServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.util.UUID;

public class GeoServiceTest {

    private GeoService geoService;

    @BeforeEach
    public void setup() {
        geoService = new GeoServiceImpl();
    }

    @Test
    public void testGetAllCountries() {
        StepVerifier.create(geoService.getAllCountries())
                .expectNextMatches(country -> country.getTitle().equals("Russia"))
                .verifyComplete();
    }

    @Test
    public void testGetCitiesByCountryId() {
        UUID countryId = geoService.getAllCountries().blockFirst().getId();

        StepVerifier.create(geoService.getCitiesByCountryId(countryId))
                .expectNextMatches(city -> city.getTitle().equals("Moscow") || city.getTitle().equals("Saint Petersburg"))
                .expectNextCount(1)
                .verifyComplete();
    }
}