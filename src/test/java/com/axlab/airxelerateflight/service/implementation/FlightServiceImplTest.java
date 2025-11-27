package com.axlab.airxelerateflight.service.implementation;

import com.axlab.airxelerateflight.config.Messages;
import com.axlab.airxelerateflight.domain.Flight;
import com.axlab.airxelerateflight.dto.FlightDto;
import com.axlab.airxelerateflight.exception.FunctionalException;
import com.axlab.airxelerateflight.exception.NotFoundException;
import com.axlab.airxelerateflight.mapper.FlightMapper;
import com.axlab.airxelerateflight.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FlightServiceImplTest {

    private final FlightDto flightDto = buildFlightDto(null);
    private final FlightDto savedFlightDto = buildFlightDto(FLIGHT_ID);
    private final Flight flight = buildFlight(null);
    private final Flight savedFlight = buildFlight(FLIGHT_ID);
    private static final Long FLIGHT_ID = 1L;
    private static final String FLIGHT_NUMBER = "AB123";
    private static final String NOT_FOUND_ERROR_MESSAGE = "Flight not found";
    private static final String FLIGHT_ALREADY_EXIST_ERROR_MESSAGE = "Flight already exists";
    private static final String FLIGHT_NOT_FOUND_ERROR = "error.ws.FlightNotFound";
    private static final String FLIGHT_ALREADY_EXIST_ERROR = "error.ws.FlightAlreadyExist";

    @Mock
    private FlightRepository flightRepository;
    @Mock
    private FlightMapper flightMapper;
    @Mock
    private Messages messages;

    @InjectMocks
    private FlightServiceImpl flightServiceImpl;

    @Test
    void testCreateFlightSuccessfully() {
        when(flightRepository.getByFlightNumber(FLIGHT_NUMBER)).thenReturn(Optional.empty());
        when(flightMapper.mapFlightDtoToFlight(flightDto)).thenReturn(flight);
        when(flightRepository.save(flight)).thenReturn(savedFlight);
        when(flightMapper.mapFlightToFlightDto(savedFlight)).thenReturn(savedFlightDto);

        FlightDto result = flightServiceImpl.createFlight(flightDto);

        assertThat(result)
                .isNotNull()
                .isEqualTo(savedFlightDto);
    }

    @Test
    void testCreateFlight_FlightAlreadyExists() {
        when(flightRepository.getByFlightNumber(FLIGHT_NUMBER)).thenReturn(Optional.of(savedFlight));
        when(messages.get(FLIGHT_ALREADY_EXIST_ERROR)).thenReturn(FLIGHT_ALREADY_EXIST_ERROR_MESSAGE);

        assertThrows(FunctionalException.class, () -> flightServiceImpl.createFlight(flightDto));
    }

    @Test
    void testGetFlightDtoById() throws NotFoundException {
        when(flightRepository.findById(FLIGHT_ID)).thenReturn(Optional.of(flight));
        when(flightMapper.mapFlightToFlightDto(flight)).thenReturn(flightDto);

        FlightDto result = flightServiceImpl.getFlightDtoById(FLIGHT_ID);

        verify(flightRepository, times(1)).findById(FLIGHT_ID);
        assertThat(result).isEqualTo(flightDto);
    }

    @Test
    void testGetFlightDtoByNumber() throws NotFoundException {
        when(flightRepository.getByFlightNumber(FLIGHT_NUMBER)).thenReturn(Optional.of(flight));
        when(flightMapper.mapFlightToFlightDto(flight)).thenReturn(flightDto);

        FlightDto result = flightServiceImpl.getFlightDtoByNumber(FLIGHT_NUMBER);

        verify(flightRepository, times(1)).getByFlightNumber(FLIGHT_NUMBER);
        assertThat(result).isEqualTo(flightDto);

    }

    @Test
    void testGetFlightDtoById_NotFound() {
        when(flightRepository.findById(FLIGHT_ID)).thenReturn(Optional.empty());
        when(messages.get(FLIGHT_NOT_FOUND_ERROR)).thenReturn(NOT_FOUND_ERROR_MESSAGE);

        assertThrows(NotFoundException.class, () -> flightServiceImpl.getFlightDtoById(FLIGHT_ID));
    }

    @Test
    void testGetFlightDtoByNumber_NotFound() {
        when(flightRepository.getByFlightNumber(FLIGHT_NUMBER)).thenReturn(Optional.empty());
        when(messages.get(FLIGHT_NOT_FOUND_ERROR)).thenReturn(NOT_FOUND_ERROR_MESSAGE);

        assertThrows(NotFoundException.class, () -> flightServiceImpl.getFlightDtoByNumber(FLIGHT_NUMBER));
    }

    @Test
    void testDeleteFlightById() throws NotFoundException {
        when(flightRepository.findById(FLIGHT_ID)).thenReturn(Optional.of(savedFlight));

        flightServiceImpl.deleteFlightById(FLIGHT_ID);

        verify(flightRepository, times(1)).deleteById(FLIGHT_ID);
    }

    @Test
    void testDeleteFlightByNumber() throws NotFoundException {
        when(flightRepository.getByFlightNumber(FLIGHT_NUMBER)).thenReturn(Optional.of(flight));

        flightServiceImpl.deleteFlightByNumber(FLIGHT_NUMBER);

        verify(flightRepository, times(1)).deleteByFlightNumber(FLIGHT_NUMBER);
    }

    @Test
    void testGetFlightDtoPage() {
        int page = 0;
        int size = 1;
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Flight> flightPage = new PageImpl<>(Collections.singletonList(flight));
        when(flightRepository.findAll(pageRequest)).thenReturn(flightPage);
        when(flightMapper.mapFlightToFlightDto(flight)).thenReturn(flightDto);

        Page<FlightDto> result = flightServiceImpl.getFlightDtoPage(page, size);

        assertThat(result).isNotNull();
    }

    @Test
    void testGetAllFlightDto() {
        List<Flight> flightList = Collections.singletonList(flight);
        List<FlightDto> flightDtoList = Collections.singletonList(flightDto);
        when(flightRepository.findAll()).thenReturn(flightList);
        when(flightMapper.mapFlightToFlightDto(flightList)).thenReturn(flightDtoList);

        List<FlightDto> result = flightServiceImpl.getAllFlightDto();

        assertThat(result).isEqualTo(flightDtoList);
        verify(flightRepository, times(1)).findAll();
    }

    private FlightDto buildFlightDto(Long id) {
        return FlightDto.builder()
                .id(id)
                .origin("ATR")
                .destination("ERT")
                .flightDate(LocalDate.now())
                .carrier("AER")
                .flightNumber(FLIGHT_NUMBER)
                .build();
    }

    private Flight buildFlight(Long id) {
        return Flight.builder()
                .id(id)
                .origin("ATR")
                .destination("ERT")
                .flightDate(LocalDate.now())
                .carrier("AER")
                .flightNumber(FLIGHT_NUMBER)
                .build();
    }
}
