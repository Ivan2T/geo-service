package com.social.network.geo_service.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoleTest {

    @Test
    void testEnumValues() {
        Role[] roles = Role.values();
        assertEquals(2, roles.length);
        assertTrue(java.util.Arrays.asList(roles).contains(Role.ROLE_USER));
        assertTrue(java.util.Arrays.asList(roles).contains(Role.ROLE_ADMIN));
    }

    @Test
    void testValueOf() {
        assertEquals(Role.ROLE_USER, Role.valueOf("ROLE_USER"));
        assertEquals(Role.ROLE_ADMIN, Role.valueOf("ROLE_ADMIN"));
    }
}