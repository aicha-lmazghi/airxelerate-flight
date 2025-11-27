package com.axlab.airxelerateflight.resource;

import com.axlab.airxelerateflight.dto.FlightDto;
import com.axlab.airxelerateflight.exception.NotFoundException;
import com.axlab.airxelerateflight.service.FlightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@AllArgsConstructor
public class FlightResource {
    private final FlightService flightService;

    @Operation(summary = "Create flight", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"Flight"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation", content = @Content(schema = @Schema(implementation = FlightDto.class)))})
    @PostMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public FlightDto createFlight(@RequestBody @Valid FlightDto flightDto) {
        return flightService.createFlight(flightDto);
    }

    @Operation(summary = "Delete flight by Number", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"Flight"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation"),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    @DeleteMapping("/number/{flightNumber}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteFlightByNumber(@PathVariable String flightNumber) throws NotFoundException {
        flightService.deleteFlightByNumber(flightNumber);
    }

    @Operation(summary = "Delete flight by ID", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"Flight"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation"),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteFlightById(@PathVariable Long id) throws NotFoundException {
        flightService.deleteFlightById(id);
    }

    @Operation(summary = "Get flight DTO by flight number", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"Flight"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation",
                    content = @Content(schema = @Schema(implementation = FlightDto.class))),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    @GetMapping("/by-number/{flightNumber}")
    public FlightDto getFlightDtoByNumber(@PathVariable String flightNumber) throws NotFoundException {
        return flightService.getFlightDtoByNumber(flightNumber);
    }

    @Operation(summary = "Get flight DTO by ID", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"Flight"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation",
                    content = @Content(schema = @Schema(implementation = FlightDto.class))),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    @GetMapping("/by-id/{id}")
    public FlightDto getFlightDtoById(@PathVariable Long id) throws NotFoundException {
        return flightService.getFlightDtoById(id);
    }

    @Operation(summary = "Get paginated flights", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"Flight"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation",
                    content = @Content(schema = @Schema(implementation = Page.class)))
    })
    @GetMapping("/page")
    public Page<FlightDto> getFlightDtoPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return flightService.getFlightDtoPage(page, size);
    }

    @Operation(summary = "Get all flights", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"Flight"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = FlightDto.class))))})
    @GetMapping("/all")
    public List<FlightDto> getAllFlightDto() {
        return flightService.getAllFlightDto();
    }


}
