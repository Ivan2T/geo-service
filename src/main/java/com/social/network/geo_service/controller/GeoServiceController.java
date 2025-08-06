package com.social.network.geo_service.controller;

import com.social.network.geo_service.entity.City;
import com.social.network.geo_service.entity.Country;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class GeoServiceController {

    @GetMapping("/countries")
    public Flux<Country> getCountries() {
        return Flux.fromIterable(getCountryData());
    }

    @GetMapping("/cities/{countryCode}")
    public Flux<City> getCitiesByCountry(@PathVariable String countryCode) {
        return Flux.fromIterable(getCityDataByCountry(countryCode));
    }

    private List<Country> getCountryData() {
        return Arrays.asList(
                new Country("RU", "Россия"),
                new Country("US", "США")
        );
    }

    private List<City> getCityDataByCountry(String countryCode) {
        if ("RU".equals(countryCode)) {
            UUID countryId = UUID.randomUUID();
            return Arrays.asList(
                    new City(UUID.randomUUID(), "Москва", false, countryId),
                    new City(UUID.randomUUID(), "Санкт-Петербург", false, countryId)
            );
        }
        return Collections.emptyList();
    }
}