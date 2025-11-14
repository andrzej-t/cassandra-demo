package org.atyrpa.cassandrademo.service;

import org.atyrpa.cassandrademo.domain.*;
import org.atyrpa.cassandrademo.exceptions.UserAlreadyExistsException;
import org.atyrpa.cassandrademo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final ActivityLogService activityLogService;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder encoder, ActivityLogService activityLogService) {
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.activityLogService = activityLogService;
    }

    public RegistrationResponseDto registerUser(UserDto userDto) {
        if (!userRepository.existsById(userDto.getEmail().toLowerCase())) {

            userRepository.save(new User(userDto.getEmail().toLowerCase(), encoder.encode(userDto.getPassword()), "ROLE_USER"));
            activityLogService.saveActivityLog(new ActivityLog(userDto.getEmail(), ActivityType.REGISTRATION_SUCCESS));

            return new RegistrationResponseDto("Registration was successful.");
        } else {
            activityLogService.saveActivityLog(new ActivityLog(userDto.getEmail(), ActivityType.REGISTRATION_FAILURE));
            throw new UserAlreadyExistsException("User already exists.");
        }
    }

    public LoginResponseDto logUserIn(String sessionId, String email) {

        if (!userRepository.existsById(email.toLowerCase())) {

            throw new UsernameNotFoundException("User not found.");
        }
        activityLogService.saveActivityLog(new ActivityLog(email, ActivityType.LOGIN_SUCCESS));

        return new LoginResponseDto(sessionId);
    }
}
