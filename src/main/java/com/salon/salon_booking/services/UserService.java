package com.salon.salon_booking.services;

import org.springframework.stereotype.Service;

import com.salon.salon_booking.entity.User;
import com.salon.salon_booking.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service 
public class UserService{
    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    public User saveUser(User user){
        return userRepository.save(user);

    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }


}

