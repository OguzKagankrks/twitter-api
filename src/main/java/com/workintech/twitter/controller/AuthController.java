package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.LoginRequestDTO;
import com.workintech.twitter.dto.request.RegisterRequestDTO;
import com.workintech.twitter.dto.response.AuthResponseDTO;
import com.workintech.twitter.dto.response.UserResponseDTO;
import com.workintech.twitter.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO register(@Valid @RequestBody RegisterRequestDTO request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@Valid @RequestBody LoginRequestDTO request) {
        return authService.login(request);
    }
}
