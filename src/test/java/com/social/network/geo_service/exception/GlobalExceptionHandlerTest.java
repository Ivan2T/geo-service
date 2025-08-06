package com.social.network.geo_service.exception;

import com.social.network.geo_service.controller.GeoController;
import com.social.network.geo_service.service.GeoService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(controllers = GeoController.class, excludeAutoConfiguration = {
        org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class,
        org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration.class
})
@Import({GlobalExceptionHandler.class, GlobalExceptionHandlerTest.TestConfig.class})
public class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GeoService geoService;

    @Configuration
    static class TestConfig {
        @Bean
        public GeoService geoService() {
            return Mockito.mock(GeoService.class);
        }

        @Bean
        public GeoController geoController(GeoService geoService) {
            return new GeoController(geoService);
        }
    }

    @Test
    void shouldReturnNotFoundWhenCityNotFound() throws Exception {
        UUID unknownId = UUID.randomUUID();
        Mockito.when(geoService.getCitiesByCountryId(unknownId))
                .thenThrow(new CityNotFoundException("City not found"));

        mockMvc.perform(get("/api/v1/geo/country/" + unknownId + "/city"))
                .andExpect(status().isNotFound()) // Проверка на 404 статус
                .andExpect(jsonPath("$.message").value("City not found"));
    }
}