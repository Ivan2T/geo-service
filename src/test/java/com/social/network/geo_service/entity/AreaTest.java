package com.social.network.geo_service.entity;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class AreaTest {

    @Test
    public void testSetAndGetName() {
        Area area = new Area();
        area.setName("Test Area");
        assertEquals("Test Area", area.getName());
    }

    @Test
    public void testSetAndGetCities() {
        Area area = new Area();
        City city = new City("Test City");
        area.setCities(Collections.singletonList(city));
        assertNotNull(area.getCities());
        assertEquals(1, area.getCities().size());
        assertEquals("Test City", area.getCities().get(0).getTitle());
    }
}