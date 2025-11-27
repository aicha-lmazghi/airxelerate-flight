package com.axlab.airxelerateflight.service;

import com.axlab.airxelerateflight.dto.FlightDto;
import com.axlab.airxelerateflight.exception.NotFoundException;
import org.springframework.data.domain.Page;

import java.util.List;

public interface FlightService {

    FlightDto createFlight(FlightDto flightDto);

    void deleteFlightById(Long id) throws NotFoundException;

    void deleteFlightByNumber(String flightNumber) throws NotFoundException;

    FlightDto getFlightDtoByNumber(String flightNumber) throws NotFoundException;

    FlightDto getFlightDtoById(Long id) throws NotFoundException;

    Page<FlightDto> getFlightDtoPage(int page, int size);

    List<FlightDto> getAllFlightDto();
}
