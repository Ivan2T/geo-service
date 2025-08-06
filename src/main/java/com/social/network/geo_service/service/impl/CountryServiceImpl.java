package com.social.network.geo_service.service.impl;

import com.social.network.geo_service.dto.CountryDto;
import com.social.network.geo_service.repository.CountryRepository;
import com.social.network.geo_service.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;

    @Override
    public Flux<CountryDto> getAllCountries() {
        return countryRepository.findAll()
                .map(country -> new CountryDto(country.getId(), country.getTitle()));
    }
}