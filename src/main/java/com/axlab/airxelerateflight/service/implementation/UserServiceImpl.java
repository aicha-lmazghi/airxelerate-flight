package com.axlab.airxelerateflight.service.implementation;

import com.axlab.airxelerateflight.config.Messages;
import com.axlab.airxelerateflight.domain.User;
import com.axlab.airxelerateflight.dto.UserDto;
import com.axlab.airxelerateflight.exception.NotFoundException;
import com.axlab.airxelerateflight.mapper.UserMapper;
import com.axlab.airxelerateflight.repository.UserRepository;
import com.axlab.airxelerateflight.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private static final String USER_NOT_FOUND_ERROR = "error.ws.UserNotFound";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final Messages messages;

    @Override
    public void saveUserDto(UserDto userDto) {
        log.info("Start Service UserService.saveUserDto userDto: {}", userDto);

        User existingUser = userRepository.findByUsername(userDto.getUsername()).orElse(null);
        User user = userMapper.mapUserDtoToUser(userDto);
        if (existingUser != null) {
            user.setId(existingUser.getId());
        }
        if (existingUser == null || !passwordEncoder.matches(userDto.getPassword(), existingUser.getPassword())) {
            user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        } else {
            user.setPassword(existingUser.getPassword());
        }
        userRepository.save(user);

        log.info("End Service UserService.saveUserDto userDto: {}", userDto);
    }

    @Override
    public User findByUserName(String username) throws NotFoundException {
        log.info("Start Service AuthenticationService.findByUserName username: {}", username);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException(MessageFormat.format(messages.get(USER_NOT_FOUND_ERROR), username)));

        log.info("End Service AuthenticationService.findByUserName username: {}", username);
        return user;
    }
}
