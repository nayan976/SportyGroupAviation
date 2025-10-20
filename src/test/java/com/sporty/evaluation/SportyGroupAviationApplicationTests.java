package com.sporty.evaluation;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SportyGroupAviationApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetAirportInformationWithValidAirportCode() throws Exception {
        mockMvc.perform(get("/api/v1/airport")
                        .param("airportCode", "KATL")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("SportyGroupAdmin", "password123"))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("KATL")));
    }

    @Test
    void testGetAirportInformationWithInvalidValidAirportCode() throws Exception {
        mockMvc.perform(get("/api/v1/airport")
                        .param("airportCode", "KATL123")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("SportyGroupAdmin", "password123"))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetAirportInformationWithInvalidAuth() throws Exception {
        mockMvc.perform(get("/api/v1/airport")
                        .param("airportCode", "KATL")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("SportyGroupAdmin", "wrongpass")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetAirportInformationWithoutAuth() throws Exception {
        mockMvc.perform(get("/api/v1/airport"))
                .andExpect(status().isUnauthorized());
    }
}
