package org.atyrpa.cassandrademo.controller;

import org.atyrpa.cassandrademo.domain.*;
import org.atyrpa.cassandrademo.service.ActivityLogService;
import org.atyrpa.cassandrademo.service.SessionService;
import org.atyrpa.cassandrademo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final SessionService sessionService;
    private final ActivityLogService activityLogService;

    @Autowired
    public UserController(UserService userService, SessionService sessionService, ActivityLogService activityLogService) {
        this.userService = userService;
        this.sessionService = sessionService;
        this.activityLogService = activityLogService;
    }

    @PostMapping(value = "/register")
    public ResponseEntity<RegistrationResponseDto> registerUser(@RequestBody UserDto userDto) {

        return ResponseEntity.ok(userService.registerUser(userDto));
    }

    @GetMapping(value = "/login")
    public LoginResponseDto logIn() {

        return userService.logUserIn(sessionService.getSessionId(), sessionService.getUsername());
    }

    @PostMapping(value = "/logout")
    public LogoutResponseDto logout() {
        activityLogService.saveActivityLog(new ActivityLog(sessionService.getUsername(), ActivityType.LOGOUT_SUCCESS));
        finishLogOut();

        return new LogoutResponseDto("Logged out successfully");
    }

    @GetMapping(value = "/finish")
    private void finishLogOut() {
    }
}
