package com.salon.salon_booking.repository;

import com.salon.salon_booking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

     Optional<User> findByEmail(String email);
}