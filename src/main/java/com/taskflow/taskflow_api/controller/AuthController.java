package com.taskflow.taskflow_api.controller;

import com.taskflow.taskflow_api.dto.request.LoginRequest;
import com.taskflow.taskflow_api.dto.request.RegisterRequest;
import com.taskflow.taskflow_api.dto.response.AuthResponse;
import com.taskflow.taskflow_api.dto.response.UserResponse;
import com.taskflow.taskflow_api.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    //register
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid@RequestBody RegisterRequest req){
        return userService.register(req);
    }

    //login
    @PostMapping("/login")
    public AuthResponse login(@Valid@RequestBody LoginRequest req){
        return userService.login(req);
    }

}
