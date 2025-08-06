package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.CityDto;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.UUID;

class CityServiceTest {

    @Test
    void testGetCitiesByCountryId() {
        UUID countryId = UUID.randomUUID();

        CityDto mockCity = new CityDto();
        mockCity.setId(UUID.randomUUID());
        mockCity.setTitle("TestCity");
        mockCity.setCountryId(countryId);
        mockCity.setIsDeleted(false);

        CityService cityService = cid -> Flux.just(mockCity);

        StepVerifier.create(cityService.getCitiesByCountryId(countryId))
                .expectNextMatches(city ->
                        city.getTitle().equals("TestCity") &&
                                city.getCountryId().equals(countryId)
                )
                .verifyComplete();
    }
}