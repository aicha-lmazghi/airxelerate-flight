package com.axlab.airxelerateflight.service.implementation;

import com.axlab.airxelerateflight.config.Messages;
import com.axlab.airxelerateflight.domain.Flight;
import com.axlab.airxelerateflight.dto.FlightDto;
import com.axlab.airxelerateflight.enumeration.FlightIdentifierTypeEnum;
import com.axlab.airxelerateflight.exception.FunctionalException;
import com.axlab.airxelerateflight.exception.NotFoundException;
import com.axlab.airxelerateflight.mapper.FlightMapper;
import com.axlab.airxelerateflight.repository.FlightRepository;
import com.axlab.airxelerateflight.service.FlightService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.MessageFormat;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FlightServiceImpl implements FlightService {
    private static final String FLIGHT_NOT_FOUND_ERROR = "error.ws.FlightNotFound";
    private static final String FLIGHT_ALREADY_EXIST_ERROR = "error.ws.FlightAlreadyExist";

    private final FlightRepository flightRepository;
    private final FlightMapper flightMapper;
    private final Messages messages;

    @Override
    public FlightDto createFlight(FlightDto flightDto) {
        log.info("Start Service FlightService.createFlight with flightDto: {}", flightDto);

        // Check if a flight with the same flight number already exists
        flightRepository.getByFlightNumber(flightDto.getFlightNumber())
                .ifPresent(existing -> {
                    throw new FunctionalException(MessageFormat.format(
                            messages.get(FLIGHT_ALREADY_EXIST_ERROR),
                            flightDto.getFlightNumber()
                    ));
                });

        Flight savedFlight = flightRepository.save(flightMapper.mapFlightDtoToFlight(flightDto));
        FlightDto savedFlightDto = flightMapper.mapFlightToFlightDto(savedFlight);

        log.info("End Service FlightService.createFlight with savedFlightDto: {}", savedFlightDto);
        return savedFlightDto;
    }

    private Flight getFlightById(Long id) throws NotFoundException {
        log.info("Start Service FlightService.getFlightById id: {}", id);

        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(MessageFormat.format(messages.get(FLIGHT_NOT_FOUND_ERROR), FlightIdentifierTypeEnum.ID.getLabel(), id)));

        log.info("End Service FlightService.getFlightById id: {}", id);
        return flight;
    }

    private Flight getFlightByNumber(String flightNumber) throws NotFoundException {
        log.info("Start Service FlightService.getFlightByNumber by number: {}", flightNumber);

        Flight flight = flightRepository.getByFlightNumber(flightNumber)
                .orElseThrow(() -> new NotFoundException(MessageFormat.format(messages.get(FLIGHT_NOT_FOUND_ERROR), FlightIdentifierTypeEnum.NUMBER.getLabel(), flightNumber)));

        log.info("End Service FlightService.getFlightByNumber by number: {}", flightNumber);
        return flight;
    }

    @Override
    public FlightDto getFlightDtoById(Long id) throws NotFoundException {
        log.info("Start Service FlightService.getFlightDtoById ID: {}", id);

        Flight flight = getFlightById(id);
        FlightDto flightDto = flightMapper.mapFlightToFlightDto(flight);

        log.info("End Service FlightService.getFlightDtoById ID: {} with result: {}", id, flightDto);
        return flightDto;
    }

    @Override
    public FlightDto getFlightDtoByNumber(String flightNumber) throws NotFoundException {
        log.info("Start Service FlightService.getFlightDtoByNumber by number: {}", flightNumber);

        Flight flight = getFlightByNumber(flightNumber);
        FlightDto flightDto = flightMapper.mapFlightToFlightDto(flight);

        log.info("End Service FlightService.getFlightDtoByNumber by number: {} with result: {}", flightNumber, flightDto);
        return flightDto;
    }

    @Override
    public void deleteFlightById(Long id) throws NotFoundException {
        log.info("Start Service FlightService.deleteFlightById by ID: {}", id);

        Flight flight = getFlightById(id);
        flightRepository.deleteById(flight.getId());

        log.info("End Service FlightService.deleteFlightById by ID: {}", id);
    }

    @Override
    @Transactional
    public void deleteFlightByNumber(String flightNumber) throws NotFoundException {
        log.info("Start Service FlightService.deleteFlightByNumber by flightNumber: {}", flightNumber);

        Flight flight = getFlightByNumber(flightNumber);
        flightRepository.deleteByFlightNumber(flight.getFlightNumber());

        log.info("End Service FlightService.deleteFlightByNumber by flightNumber: {}", flightNumber);
    }

    @Override
    public Page<FlightDto> getFlightDtoPage(int page, int size) {
        log.info("Start Service FlightService.getFlightDtoPage by page: {} size: {}", page, size);

        Page<Flight> flightPage = flightRepository.findAll(PageRequest.of(page, size));
        Page<FlightDto> flightDtosPage = flightPage.map(flightMapper::mapFlightToFlightDto);

        log.info("End Service FlightService.getFlightDtoPage  by page: {} size: {} with result size: {}", page, size, flightDtosPage.getTotalElements());
        return flightDtosPage;
    }

    @Override
    public List<FlightDto> getAllFlightDto() {
        log.info("Start Service FlightService.getAllFlightDto");

        List<Flight> flightList = flightRepository.findAll();
        List<FlightDto> flightDtoList = flightMapper.mapFlightToFlightDto(flightList);

        log.info("End Service FlightService.getAllFlightDto with result size : {}", flightDtoList.size());
        return flightDtoList;
    }
}
