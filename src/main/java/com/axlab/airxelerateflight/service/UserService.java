package com.axlab.airxelerateflight.service;

import com.axlab.airxelerateflight.domain.User;
import com.axlab.airxelerateflight.dto.UserDto;
import com.axlab.airxelerateflight.exception.NotFoundException;

public interface UserService {

    void saveUserDto(UserDto userDto);

    User findByUserName(String userName) throws NotFoundException;
}
