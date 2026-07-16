package com.bidhub.service;

import com.bidhub.dto.LoginRequest;
import com.bidhub.dto.RegisterRequest;

public interface UserService {

    String register(RegisterRequest request);
    String login(LoginRequest request);
}