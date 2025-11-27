package com.axlab.airxelerateflight.resource;

import com.axlab.airxelerateflight.config.JwtAuthenticationFilter;
import com.axlab.airxelerateflight.utils.JwtUtil;
import com.axlab.airxelerateflight.dto.FlightDto;
import com.axlab.airxelerateflight.service.FlightService;
import com.axlab.airxelerateflight.utils.JSONUtility;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FlightResource.class)
@AutoConfigureMockMvc(addFilters = false)
class FlightResourceTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockitoBean
    private AuthenticationProvider authenticationProvider;

    @MockitoBean
    private FlightService flightService;

    private final FlightDto flightDto = buildFlightDto(null);
    private final FlightDto savedFlightDto = buildFlightDto(FLIGHT_ID);
    private static final String FLIGHT_NUMBER = "5823";
    private static final Long FLIGHT_ID = 1L;

    @Test
    void testCreateFlight() throws Exception {
        when(flightService.createFlight(flightDto)).thenReturn(savedFlightDto);
        mockMvc.perform(post("/api/flights")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSONUtility.mapToJson(flightDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(JSONUtility.mapToJson(savedFlightDto)));
    }

    @Test
    void testDeleteFlightByNumber() throws Exception {
        doNothing().when(flightService).deleteFlightByNumber(FLIGHT_NUMBER);

        mockMvc.perform(delete("/api/flights/number/{flightNumber}", FLIGHT_NUMBER)
                        .with(csrf()))
                .andExpect(status().isOk());

    }

    @Test
    void testDeleteFlightById() throws Exception {
        doNothing().when(flightService).deleteFlightById(FLIGHT_ID);

        mockMvc.perform(delete("/api/flights/{id}", FLIGHT_ID)
                        .with(csrf()))
                .andExpect(status().isOk());
    }

    @Test
    void testGetFlightDtoByNumber() throws Exception {
        when(flightService.getFlightDtoByNumber(FLIGHT_NUMBER)).thenReturn(flightDto);

        mockMvc.perform(get("/api/flights/by-number/{flightNumber}", FLIGHT_NUMBER))
                .andExpect(status().isOk())
                .andExpect(content().string(JSONUtility.mapToJson(flightDto)));
    }

    @Test
    void testGetFlightDtoById() throws Exception {
        when(flightService.getFlightDtoById(FLIGHT_ID)).thenReturn(flightDto);

        mockMvc.perform(get("/api/flights/by-id/{id}", FLIGHT_ID))
                .andExpect(status().isOk())
                .andExpect(content().string(JSONUtility.mapToJson(flightDto)));
    }

    @Test
    void testGetFlightDtoPage() throws Exception {
        int page = 0;
        int size = 10;
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<FlightDto> flightDtoPage = new PageImpl<>(List.of(flightDto), pageRequest, 1);
        when(flightService.getFlightDtoPage(page, size)).thenReturn(flightDtoPage);

        mockMvc.perform(get("/api/flights/page")
                        .param("page", "0")
                        .param("size", "10")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string(JSONUtility.mapToJson(flightDtoPage)));
    }

    @Test
    void testGetAllFlightDto() throws Exception {
        List<FlightDto> flightDtoList = Collections.singletonList(flightDto);
        when(flightService.getAllFlightDto()).thenReturn(flightDtoList);

        mockMvc.perform(get("/api/flights/all"))
                .andExpect(status().isOk())
                .andExpect(content().json(JSONUtility.mapToJson(flightDtoList)));
    }

    private FlightDto buildFlightDto(Long id) {
        return FlightDto.builder()
                .id(id)
                .origin("QUI")
                .destination("LOD")
                .flightDate(LocalDate.of(2025, 10, 10))
                .carrier("AE")
                .flightNumber(FLIGHT_NUMBER)
                .build();
    }
}
