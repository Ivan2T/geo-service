package com.social.network.geo_service.controller;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.dto.CountryDto;
import com.social.network.geo_service.service.GeoService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;

import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@WebFluxTest(GeoController.class)
class GeoControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private GeoService geoService;

    @Test
    void shouldLoadGeoData() {
        webTestClient.put()
                .uri("/api/v1/geo/load")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.message").isEqualTo("Successful operation");
    }

    @Test
    void shouldReturnCountries() {
        UUID id = UUID.randomUUID();
        CountryDto dto = new CountryDto(id, "USA");
        when(geoService.getAllCountries()).thenReturn(Flux.just(dto));

        webTestClient.get()
                .uri("/api/v1/geo/country")
                .accept(APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].id").isEqualTo(id.toString())
                .jsonPath("$[0].title").isEqualTo("USA");
    }

    @Test
    void shouldReturnCitiesByCountry() {
        UUID countryId = UUID.randomUUID();
        UUID cityId = UUID.randomUUID();
        CityDto dto = new CityDto(cityId, "New York", false, countryId);
        when(geoService.getCitiesByCountryId(countryId)).thenReturn(Flux.just(dto));

        webTestClient.get()
                .uri("/api/v1/geo/country/" + countryId + "/city")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].id").isEqualTo(cityId.toString())
                .jsonPath("$[0].title").isEqualTo("New York")
                .jsonPath("$[0].countryId").isEqualTo(countryId.toString());
    }
}