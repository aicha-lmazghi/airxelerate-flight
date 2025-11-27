package com.axlab.airxelerateflight.service.implementation;

import com.axlab.airxelerateflight.config.Messages;
import com.axlab.airxelerateflight.domain.User;
import com.axlab.airxelerateflight.dto.authentication.AuthRequest;
import com.axlab.airxelerateflight.dto.authentication.AuthResponse;
import com.axlab.airxelerateflight.exception.InvalidCredentialsException;
import com.axlab.airxelerateflight.exception.NotFoundException;
import com.axlab.airxelerateflight.service.AuthenticationService;
import com.axlab.airxelerateflight.service.UserService;
import com.axlab.airxelerateflight.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final Messages messages;
    private static final String BAD_CREDENTIALS_ERROR = "error.ws.BadCredentials";

    @Override
    public AuthResponse login(AuthRequest request) throws NotFoundException {
        log.info("Start Service AuthenticationService.login");
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(), request.getPassword()
                    )
            );
            User user = userService.findByUserName(request.getUsername());
            String token = jwtUtil.generateToken(user.getUsername());
            AuthResponse authResponse = new AuthResponse(token, user.getUsername());
            log.info("End Service AuthenticationService.login");
            return authResponse;
        } catch (AuthenticationException e) {
            log.error("Bad credentials for user: {}", request.getUsername());
            throw new InvalidCredentialsException(messages.get(BAD_CREDENTIALS_ERROR));
        }
    }
}
