package com.social.network.geo_service.controller;

import com.social.network.geo_service.service.StorageService;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@WebFluxTest(StorageControllerTest.class)
class StorageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StorageService storageService;

    @Test
    void shouldUploadFileSuccessfully() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "test.txt",
                "text/plain", "hello".getBytes());

        Mockito.when(storageService.uploadFile(Mockito.any())).thenReturn("https://example.com/test.txt");

        mockMvc.perform(multipart("/api/v1/storage").file(file))
                .andExpect(status().isOk())
                .andExpect((ResultMatcher) content().string("https://example.com/test.txt"));
    }

    @Test
    void shouldHandleUploadError() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "test.txt",
                "text/plain", "hello".getBytes());

        Mockito.when(storageService.uploadFile(Mockito.any())).thenThrow(new RuntimeException("Upload failed"));

        mockMvc.perform(multipart("/api/v1/storage").file(file))
                .andExpect(status().isInternalServerError())
                .andExpect((ResultMatcher) content().string(Matchers.containsString("Ошибка загрузки")));
    }
}