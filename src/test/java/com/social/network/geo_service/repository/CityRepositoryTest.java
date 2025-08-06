package com.social.network.geo_service.repository;

import com.social.network.geo_service.entity.City;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.r2dbc.DataR2dbcTest;
import org.springframework.test.context.ActiveProfiles;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataR2dbcTest
@ActiveProfiles("test")
class CityRepositoryTest {

    @Autowired
    private CityRepository cityRepository;

    @Test
    void testSaveAndFindCity() {
        City city = new City("Test City");

        StepVerifier.create(cityRepository.save(city))
                .assertNext(saved -> {
                    assertNotNull(saved.getId());
                    assertEquals("Test City", saved.getTitle());
                })
                .verifyComplete();
    }
}