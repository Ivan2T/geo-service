package com.social.network.geo_service.dto;

import org.junit.jupiter.api.Test;
import java.util.UUID;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CountryDtoTest {

    @Test
    void testCountryDtoFields() {
        UUID id = UUID.randomUUID();

        CountryDto dto = new CountryDto();
        dto.setId(id);
        dto.setTitle("USA");
        dto.setIsDeleted(true);
        dto.setCities(List.of());

        assertEquals(id, dto.getId());
        assertEquals("USA", dto.getTitle());
        assertTrue(dto.getIsDeleted());
        assertEquals(2, dto.getCities().size());
    }
}