package com.social.network.geo_service.service.impl;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import com.social.network.geo_service.service.GeoService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
public class GeoServiceImpl implements GeoService {

    private final Map<UUID, CountryDto> countryStorage = new HashMap<>();
    private final Map<UUID, CityDto> cityStorage = new HashMap<>();

    @Override
    public Mono<Void> loadData() {
        countryStorage.clear();
        cityStorage.clear();

        UUID countryId = UUID.randomUUID();
        CountryDto country = new CountryDto();
        country.setId(countryId);
        country.setIsDeleted(false);
        country.setTitle("Russia");

        CityDto city1 = new CityDto(UUID.randomUUID(), "Moscow", false, countryId);
        CityDto city2 = new CityDto(UUID.randomUUID(), "Saint Petersburg", false, countryId);

        country.setCities(List.of(city1, city2));

        countryStorage.put(countryId, country);
        cityStorage.put(city1.getId(), city1);
        cityStorage.put(city2.getId(), city2);

        return Mono.empty();
    }

    @Override
    public Flux<CountryDto> getAllCountries() {
        return Flux.fromIterable(countryStorage.values());
    }

    @Override
    public Flux<CityDto> getCitiesByCountryId(UUID countryId) {
        return Flux.fromStream(
                cityStorage.values().stream()
                        .filter(city -> countryId.equals(city.getCountryId()))
        );
    }
}