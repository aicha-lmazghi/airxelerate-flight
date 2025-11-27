package com.axlab.airxelerateflight.resource;

import com.axlab.airxelerateflight.dto.authentication.AuthRequest;
import com.axlab.airxelerateflight.dto.authentication.AuthResponse;
import com.axlab.airxelerateflight.exception.NotFoundException;
import com.axlab.airxelerateflight.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationResource {
    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) throws NotFoundException {
        return ResponseEntity.ok(authenticationService.login(request));
    }
}
