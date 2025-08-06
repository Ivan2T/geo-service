package com.social.network.geo_service.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CityEntityTest {

    private City city;

    @BeforeEach
    void setUp() {
        city = new City();
        city.setTitle("Moscow");
        city.setIsDeleted(false);
        city.setCountryId(UUID.randomUUID());
    }

    @Test
    void testCityProperties() {
        assertEquals("Moscow", city.getTitle());
        assertFalse(city.getIsDeleted());
        assertNotNull(city.getCountryId());
    }
}