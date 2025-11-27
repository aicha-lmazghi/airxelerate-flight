package com.axlab.airxelerateflight.dto.authentication;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String username;
}
