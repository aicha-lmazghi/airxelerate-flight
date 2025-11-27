package com.axlab.airxelerateflight.service;

import com.axlab.airxelerateflight.dto.authentication.AuthRequest;
import com.axlab.airxelerateflight.dto.authentication.AuthResponse;
import com.axlab.airxelerateflight.exception.NotFoundException;

public interface AuthenticationService {

     AuthResponse login(AuthRequest request) throws NotFoundException;
}
