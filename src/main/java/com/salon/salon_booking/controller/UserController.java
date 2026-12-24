package com.salon.salon_booking.controller;

import com.salon.salon_booking.entity.User;
import com.salon.salon_booking.service.UserService;
import com.salon.salon_booking.dto.LoginRequestDTO;
import com.salon.salon_booking.dto.LoginResponseDTO;
import com.salon.salon_booking.dto.UserRequestDTO;
import com.salon.salon_booking.dto.UserResponseDTO;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.salon.salon_booking.dto.LoginRequestDTO;
import com.salon.salon_booking.dto.LoginResponseDTO;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponseDTO registerUser(
            @RequestBody UserRequestDTO request) {

        return userService.registerUser(request);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/login")
public LoginResponseDTO loginUser(
        @RequestBody LoginRequestDTO request) {

    return userService.loginUser(request);
}
}

