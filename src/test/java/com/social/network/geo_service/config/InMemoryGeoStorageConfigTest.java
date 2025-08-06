package com.social.network.geo_service.config;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryGeoStorageConfigTest {

    private final InMemoryGeoStorageConfig config = new InMemoryGeoStorageConfig();

    @Test
    void countryStorage_ShouldReturnEmptyMap() {
        Map<UUID, CountryDto> result = config.countryStorage();
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void cityStorage_ShouldReturnEmptyMap() {
        Map<UUID, CityDto> result = config.cityStorage();
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
