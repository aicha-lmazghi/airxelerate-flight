package com.axlab.airxelerateflight.mapper;

import com.axlab.airxelerateflight.domain.User;
import com.axlab.airxelerateflight.dto.UserDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User mapUserDtoToUser(UserDto userDto);
}
