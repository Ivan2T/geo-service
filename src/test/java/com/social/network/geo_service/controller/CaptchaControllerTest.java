package com.social.network.geo_service.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest(CaptchaController.class)
class CaptchaControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void shouldReturnCaptchaImage() {
        webTestClient.get()
                .uri("/api/captcha")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("image/png");
    }
}