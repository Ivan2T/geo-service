package com.social.network.geo_service.service;

import com.social.network.geo_service.entity.Area;
import com.social.network.geo_service.entity.City;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AdminServiceTest {

    @Test
    public void testGetCitiesFromHH() {
        RestTemplate restTemplate = mock(RestTemplate.class);
        RestTemplateBuilder builder = mock(RestTemplateBuilder.class);
        when(builder.build()).thenReturn(restTemplate);

        AdminService adminService = new AdminService(builder);

        City city = new City();
        city.setTitle("Test City");

        Area area = new Area();
        area.setName("Area1");
        area.setCities(List.of(city));

        List<Area> areaList = List.of(area);
        ResponseEntity<List<Area>> responseEntity = new ResponseEntity<>(areaList, HttpStatus.OK);

        when(restTemplate.exchange(
                eq("https://api.hh.ru/areas"),
                eq(HttpMethod.GET),
                isNull(),
                any(ParameterizedTypeReference.class))
        ).thenReturn(responseEntity);

        List<City> cities = adminService.getCitiesFromHH();

        assertEquals(1, cities.size());
        assertEquals("Test City", cities.get(0).getTitle());
    }
}