package com.jumbo.storelocator.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class StoreControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void findNearest_returnsClosestStoreFirst() throws Exception {
        mockMvc.perform(get("/api/v1/stores/nearest")
                        .param("lat", "52.0116")
                        .param("lng", "4.3571"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].addressName").value("Jumbo Test Delft"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"91", "-91", "abc"})
    void findNearest_invalidLatReturns400(String lat) throws Exception {
        mockMvc.perform(get("/api/v1/stores/nearest")
                        .param("lat", lat)
                        .param("lng", "4.3571"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void findNearest_missingParamReturns400() throws Exception {
        mockMvc.perform(get("/api/v1/stores/nearest")
                        .param("lat", "52.0116"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void findByUuid_validReturnsStore() throws Exception {
        mockMvc.perform(get("/api/v1/stores/test-uuid-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Delft"));
    }

    @Test
    void findByUuid_invalidReturns404() throws Exception {
        mockMvc.perform(get("/api/v1/stores/nonexistent"))
                .andExpect(status().isNotFound());
    }
}