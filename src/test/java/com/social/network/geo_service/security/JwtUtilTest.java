package com.social.network.geo_service.security;

import io.jsonwebtoken.MalformedJwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;
    private String username;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "secret", "test_secret_key");
        ReflectionTestUtils.setField(jwtUtil, "expiration", 3600000L); // 1 hour
    }

    @Test
    void testGenerateAndValidateToken() {
        String email = "test@example.com";
        String token = jwtUtil.generateToken(username);

        assertNotNull(token);
        assertEquals(email, jwtUtil.extractEmail(token));
        assertTrue(jwtUtil.validateToken(token, email));
    }

    @Test
    void testInvalidToken() {
        String invalidToken = "invalid.jwt.token";
        assertThrows(Exception.class, () -> jwtUtil.extractEmail(invalidToken));
        assertFalse(jwtUtil.validateToken(invalidToken, "test@example.com"));
    }
}