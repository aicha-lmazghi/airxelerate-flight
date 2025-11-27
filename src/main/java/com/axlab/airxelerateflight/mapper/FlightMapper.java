package com.axlab.airxelerateflight.mapper;

import com.axlab.airxelerateflight.domain.Flight;
import com.axlab.airxelerateflight.dto.FlightDto;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface FlightMapper {

    Flight mapFlightDtoToFlight(FlightDto flightDto);
    FlightDto mapFlightToFlightDto(Flight flight);
    List<FlightDto> mapFlightToFlightDto(List<Flight> flightList);
}
