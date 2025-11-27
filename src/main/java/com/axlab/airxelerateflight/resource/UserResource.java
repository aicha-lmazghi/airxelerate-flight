package com.axlab.airxelerateflight.resource;

import com.axlab.airxelerateflight.dto.UserDto;
import com.axlab.airxelerateflight.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserResource {

    private final UserService userService;

    @Operation(summary = "Create user", security = {@SecurityRequirement(name = "bearer-key")}, tags = {"User"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful Operation")})
    @PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE)
    public void saveUserDto(@RequestBody @Valid UserDto userDto) {
        userService.saveUserDto(userDto);
    }

}
