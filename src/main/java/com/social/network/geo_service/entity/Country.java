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
@Table("geo_schema.countries")
public class Country {

    @Id
    private UUID id;
    private String title;
    private Boolean isDeleted;

    public Country(String code, String title) {
        this.id = UUID.nameUUIDFromBytes(code.getBytes());
        this.title = title;
        this.isDeleted = false;
    }

    public Country(UUID id, String title) {
        this.id = id;
        this.title = title;
        this.isDeleted = false;
    }
}