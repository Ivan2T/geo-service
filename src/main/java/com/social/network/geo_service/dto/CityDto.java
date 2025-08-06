package com.social.network.geo_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CityDto {
    private UUID id;
    private Boolean isDeleted;
    private String title;
    private UUID countryId;

    public CityDto(UUID id, String title, UUID countryId) {
        this.id = id;
        this.title = title;
        this.countryId = countryId;
        this.isDeleted = false;
    }

    public CityDto(UUID id, String title, boolean isDeleted, UUID countryId) {
        this.id = id;
        this.title = title;
        this.isDeleted = isDeleted;
        this.countryId = countryId;
    }
}