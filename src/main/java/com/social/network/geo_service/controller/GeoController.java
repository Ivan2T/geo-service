package com.social.network.geo_service.controller;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import com.social.network.geo_service.service.GeoService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

import java.util.UUID;


@RestController
@RequestMapping("/geo")
@RequiredArgsConstructor
public class GeoController {

    private final GeoService geoService;

    @PostMapping("/load")
    public Mono<Void> loadData() {
        return geoService.loadData();
    }

    @GetMapping("/countries")
    public Flux<CountryDto> getAllCountries() {
        return geoService.getAllCountries();
    }

    @GetMapping("/cities")
    public Flux<CityDto> getCitiesByCountryId(@RequestParam UUID countryId) {
        return geoService.getCitiesByCountryId(countryId);
    }
}