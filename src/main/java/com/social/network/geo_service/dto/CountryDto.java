package com.social.network.geo_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryDto {
    private UUID id;
    private Boolean isDeleted;
    private String title;
    private List<CityDto> cities;

    public CountryDto(UUID id, String title) {
        this.id = id;
        this.title = title;
        this.isDeleted = false;
        this.cities = null;
    }
}