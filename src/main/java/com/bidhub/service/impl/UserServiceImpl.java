package com.bidhub.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bidhub.dto.LoginRequest;
import com.bidhub.dto.RegisterRequest;
import com.bidhub.entity.User;
import com.bidhub.repository.UserRepository;
import com.bidhub.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());

        userRepository.save(user);

        return "User Registered Successfully";
    }
    
    @Override
    public String login(LoginRequest request) {

        Optional<User> userOptional =
                userRepository.findByEmail(request.getEmail());

        if(userOptional.isEmpty()) {
            return "User Not Found";
        }

        User user = userOptional.get();

        if(!user.getPassword().equals(request.getPassword())) {
            return "Invalid Password";
        }

        return "Login Successful";
    }
}