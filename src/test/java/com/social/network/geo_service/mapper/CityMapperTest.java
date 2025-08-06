package com.social.network.geo_service.mapper;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.entity.City;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CityMapperTest {

    private final CityMapper mapper = Mappers.getMapper(CityMapper.class);

    @Test
    void testToDto() {
        UUID id = UUID.randomUUID();
        City city = new City(id, "New York", false, UUID.randomUUID());

        CityDto dto = mapper.toDto(city);

        assertEquals(city.getId(), dto.getId());
        assertEquals(city.getTitle(), dto.getTitle());
        assertEquals(city.getIsDeleted(), dto.getIsDeleted());
        assertEquals(city.getCountryId(), dto.getCountryId());
    }

    @Test
    void testToDtoList() {
        City city1 = new City(UUID.randomUUID(), "City1", false, UUID.randomUUID());
        City city2 = new City(UUID.randomUUID(), "City2", true, UUID.randomUUID());

        List<CityDto> dtoList = mapper.toDtoList(List.of(city1, city2));

        assertEquals(2, dtoList.size());
        assertEquals("City1", dtoList.get(0).getTitle());
        assertEquals("City2", dtoList.get(1).getTitle());
    }
}