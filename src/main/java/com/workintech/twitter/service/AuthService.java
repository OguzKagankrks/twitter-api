package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.LoginRequestDTO;
import com.workintech.twitter.dto.request.RegisterRequestDTO;
import com.workintech.twitter.dto.response.AuthResponseDTO;
import com.workintech.twitter.dto.response.UserResponseDTO;

public interface AuthService {

    UserResponseDTO register(RegisterRequestDTO request);

    AuthResponseDTO login(LoginRequestDTO request);
}
