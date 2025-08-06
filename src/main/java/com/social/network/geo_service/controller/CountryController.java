package com.social.network.geo_service.controller;

import com.social.network.geo_service.dto.CountryDto;
import com.social.network.geo_service.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/country")
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

//    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public Flux<CountryDto> getAllCountries() {
        return countryService.getAllCountries();
    }
}