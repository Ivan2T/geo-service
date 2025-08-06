package com.social.network.geo_service.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.web.client.RestTemplateBuilder;

import static org.junit.jupiter.api.Assertions.*;

class RestTemplateConfigTest {

    private final RestTemplateConfig config = new RestTemplateConfig();

    @Test
    void restTemplateBuilder_ShouldNotBeNull() {
        RestTemplateBuilder builder = config.restTemplateBuilder();
        assertNotNull(builder);
    }
}
