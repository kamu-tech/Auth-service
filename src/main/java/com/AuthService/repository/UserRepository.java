package com.AuthService.repository;

import com.AuthService.entity.User;
import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String userName);
    Optional<User> findByEmail(String email);
    Boolean existsByUsername(String userName);
    Boolean existsByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email);

}
