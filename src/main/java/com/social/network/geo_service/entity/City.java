package com.social.network.geo_service.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("cities")
public class City {

    @Id
    private UUID id;
    private String title;
    private Boolean isDeleted;
    private UUID countryId;

    public City(String title) {
        this.id = UUID.randomUUID(); // временно, для моков
        this.title = title;
        this.isDeleted = false;
        this.countryId = null;
    }

    public City(String title, UUID countryId) {
        this.id = UUID.randomUUID(); // временно
        this.title = title;
        this.isDeleted = false;
        this.countryId = countryId;
    }
}