package com.axlab.airxelerateflight.repository;

import com.axlab.airxelerateflight.domain.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    Optional<Flight> getByFlightNumber(String flightNumber);

    void deleteByFlightNumber(String flightNumber);

}
