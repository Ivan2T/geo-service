package com.social.network.geo_service.dto;

import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class CityDtoTest {

    @Test
    void testCityDtoFields() {
        UUID id = UUID.randomUUID();
        UUID countryId = UUID.randomUUID();

        CityDto dto = new CityDto();
        dto.setId(id);
        dto.setCountryId(countryId);
        dto.setTitle("New York");
        dto.setIsDeleted(false);

        assertEquals(id, dto.getId());
        assertEquals(countryId, dto.getCountryId());
        assertEquals("New York", dto.getTitle());
        assertFalse(dto.getIsDeleted());
    }
}