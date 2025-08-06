package com.social.network.geo_service.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.WebFilter;

import static org.mockito.Mockito.*;

@WebFluxTest(controllers = JwtFilterTest.DummyController.class)
@Import(JwtFilter.class)
class JwtFilterTest {

    @MockBean
    private JwtUtil jwtUtil;

    private WebTestClient webTestClient;

    @BeforeEach
    void setUp() {
        JwtFilter jwtFilter = new JwtFilter(jwtUtil);
        webTestClient = WebTestClient.bindToController(new DummyController())
                .webFilter(jwtFilter)
                .build();
    }

    @Test
    void shouldAllowPublicEndpoint() {
        webTestClient.get()
                .uri("/api/captcha")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void shouldAllowWithValidToken() {
        String token = "Bearer test.jwt.token";

        when(jwtUtil.extractEmail("test.jwt.token")).thenReturn("user@example.com");
        when(jwtUtil.validateToken("test.jwt.token", "user@example.com")).thenReturn(true);

        webTestClient.get()
                .uri("/admin/test")
                .header(HttpHeaders.AUTHORIZATION, token)
                .exchange()
                .expectStatus().isOk();

        verify(jwtUtil).extractEmail("test.jwt.token");
        verify(jwtUtil).validateToken("test.jwt.token", "user@example.com");
    }

    @RestController
    static class DummyController {
        @GetMapping({"/api/captcha", "/admin/test"})
        public String testEndpoint() {
            return "ok";
        }
    }
}