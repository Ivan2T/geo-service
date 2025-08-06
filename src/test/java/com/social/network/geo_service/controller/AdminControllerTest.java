package com.social.network.geo_service.controller;

import com.social.network.geo_service.entity.City;
import com.social.network.geo_service.service.AdminService;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import java.util.List;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@WebFluxTest(AdminController.class)
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AdminService adminService;

    @Test
    void shouldReturnListOfCities() throws Exception {
        List<City> cities = List.of(new City("Moscow"), new City("Paris"));
        Mockito.when(adminService.getCitiesFromHH()).thenReturn(cities);

        mockMvc.perform(get("/api/admin/cities"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void shouldHandleException() throws Exception {
        Mockito.when(adminService.getCitiesFromHH()).thenThrow(new RuntimeException("HH failed"));

        mockMvc.perform(get("/api/admin/cities"))
                .andExpect(status().isInternalServerError())
                .andExpect((ResultMatcher) content().string(Matchers.containsString("Ошибка при получении данных")));
    }
}