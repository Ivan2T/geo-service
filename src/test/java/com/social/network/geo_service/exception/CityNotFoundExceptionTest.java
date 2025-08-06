package com.social.network.geo_service.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityNotFoundExceptionTest {

    @Test
    void testMessage() {
        String message = "City not found";
        CityNotFoundException exception = new CityNotFoundException(message);
        assertEquals(message, exception.getMessage());
    }
}