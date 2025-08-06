package com.social.network.geo_service.entity;

import org.junit.jupiter.api.Test;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CityTest {

    @Test
    public void testCityConstructorAndGetters() {
        City city = new City("New York");
        assertEquals("New York", city.getTitle());
        assertNull(city.getCountryId());
        assertFalse(city.getIsDeleted());
    }

    @Test
    public void testAllArgsConstructor() {
        UUID id = UUID.randomUUID();
        UUID countryId = UUID.randomUUID();
        City city = new City(id, "Los Angeles", false, countryId);

        assertEquals(id, city.getId());
        assertEquals("Los Angeles", city.getTitle());
        assertEquals(countryId, city.getCountryId());
        assertFalse(city.getIsDeleted());
    }

    @Test
    public void testSetters() {
        City city = new City();
        UUID id = UUID.randomUUID();
        UUID countryId = UUID.randomUUID();

        city.setId(id);
        city.setTitle("Chicago");
        city.setIsDeleted(true);
        city.setCountryId(countryId);

        assertEquals(id, city.getId());
        assertEquals("Chicago", city.getTitle());
        assertTrue(city.getIsDeleted());
        assertEquals(countryId, city.getCountryId());
    }
}