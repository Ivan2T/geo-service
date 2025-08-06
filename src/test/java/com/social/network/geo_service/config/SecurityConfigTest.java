package com.social.network.geo_service.config;

import com.social.network.geo_service.security.JwtFilter;
import com.social.network.geo_service.security.JwtUtil;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest
@Import({SecurityConfig.class, JwtFilter.class})
class SecurityConfigTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private JwtUtil jwtUtil;

    @Test
    void testPublicEndpointIsAccessible() {
        webTestClient.get()
                .uri("/api/captcha")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void testProtectedEndpointWithoutTokenReturnsUnauthorized() {
        webTestClient.get()
                .uri("/admin/test")
                .exchange()
                .expectStatus().isUnauthorized();
    }

    @Test
    void testProtectedEndpointWithValidToken() {
        String token = "valid.jwt.token";
        Mockito.when(jwtUtil.extractEmail(token)).thenReturn("user@example.com");
        Mockito.when(jwtUtil.validateToken(token, "user@example.com")).thenReturn(true);

        webTestClient.get()
                .uri("/admin/test")
                .header("Authorization", "Bearer " + token)
                .exchange()
                .expectStatus().isForbidden();
    }
}