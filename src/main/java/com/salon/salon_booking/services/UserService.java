package com.salon.salon_booking.service;
import com.salon.salon_booking.dto.LoginRequestDTO;
import com.salon.salon_booking.dto.LoginResponseDTO;
import java.util.Optional;

import com.salon.salon_booking.entity.User;
import com.salon.salon_booking.repository.UserRepository;
import com.salon.salon_booking.dto.LoginRequestDTO;
import com.salon.salon_booking.dto.LoginResponseDTO;
import com.salon.salon_booking.dto.UserRequestDTO;
import com.salon.salon_booking.dto.UserResponseDTO;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public UserResponseDTO registerUser(UserRequestDTO request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        String encryptedPassword =
                passwordEncoder.encode(request.getPassword());

        User user = new User(
                request.getName(),
                request.getEmail(),
                encryptedPassword,
                "CUSTOMER"
        );

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public Optional<User> getUserById(Long id) {
    return userRepository.findById(id);
}

public LoginResponseDTO loginUser(LoginRequestDTO request) {

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

    boolean passwordMatches = passwordEncoder.matches(
            request.getPassword(),
            user.getPassword()
    );

    if (!passwordMatches) {
        throw new RuntimeException("Invalid password");
    }

    return new LoginResponseDTO(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole(),
            "Login successful"
    );
}
}