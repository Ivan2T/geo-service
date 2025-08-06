package com.social.network.geo_service.service.impl;

import com.social.network.geo_service.dto.CountryDto;
import com.social.network.geo_service.repository.CountryRepository;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.mockito.Mockito.*;

class CountryServiceImplTest {

    @Test
    void getAllCountries_shouldReturnList() {
        CountryRepository mockRepo = mock(CountryRepository.class);
        UUID id = UUID.randomUUID();
        var country = new CountryDto(id, "Russia");
        when(mockRepo.findAll()).thenReturn(Flux.just(new com.social.network.geo_service.entity.Country(id, "Russia")));

        CountryServiceImpl service = new CountryServiceImpl(mockRepo);
        StepVerifier.create(service.getAllCountries())
                .expectNextMatches(dto -> dto.getId().equals(id) && dto.getTitle().equals("Russia"))
                .verifyComplete();
    }
}