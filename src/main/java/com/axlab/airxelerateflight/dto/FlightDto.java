package com.axlab.airxelerateflight.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlightDto {

    private  Long id;

    @NotBlank(message = "Carrier is required")
    @Pattern(regexp = "^[A-Z]{2,3}$", message = "Carrier must be a valid IATA carrier code (2 or 3 uppercase letters)")
    private String carrier;

    @NotBlank(message = "Flight number is required")
    @Pattern(regexp = "^[0-9]{4}$", message = "Flight number must be exactly 4 digits")
    private String flightNumber;

    @NotNull(message = "Flight date is required")
    private LocalDate flightDate;

    @NotBlank(message = "Origin is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Origin must be a valid IATA airport code (3 uppercase letters)")
    private String origin;

    @NotBlank(message = "Destination is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Destination must be a valid IATA airport code (3 uppercase letters)")
    private String destination;
}



