package com.parametros.extremos.tourismadmin.service;

import com.parametros.extremos.tourismadmin.model.User;
import com.parametros.extremos.tourismadmin.dto.UserDto;
import com.parametros.extremos.tourismadmin.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        // Prevent duplicate usernames (DB also enforces unique constraint).
        if (user != null && user.getUsername() != null) {
            java.util.Optional<User> existing = userRepository.findByUsername(user.getUsername());
            if (existing.isPresent()) {
                throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT, "Username already exists");
            }
        }
        return userRepository.save(user);
    }

    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
        // Update only non-null fields to avoid overwriting existing required values with nulls
        if (userDetails.getUsername() != null && !userDetails.getUsername().equals(user.getUsername())) {
            // check for username conflict
            java.util.Optional<User> existing = userRepository.findByUsername(userDetails.getUsername());
            if (existing.isPresent() && !existing.get().getId().equals(id)) {
                throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT, "Username already exists");
            }
            user.setUsername(userDetails.getUsername());
        }
        if (userDetails.getPassword() != null) {
            user.setPassword(userDetails.getPassword());
        }
        if (userDetails.getEmail() != null) {
            user.setEmail(userDetails.getEmail());
        }
        if (userDetails.getFullName() != null) {
            user.setFullName(userDetails.getFullName());
        }

        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Authentication helpers used by AuthController
    public ResponseEntity<?> registerUser(UserDto userDto) {
        if (userDto == null || userDto.getUsername() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid user data");
        }
        java.util.Optional<User> existing = userRepository.findByUsername(userDto.getUsername());
        if (existing.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists");
        }
        User u = new User();
        u.setUsername(userDto.getUsername());
        u.setPassword(userDto.getPassword());
        u.setEmail(userDto.getEmail());
        u.setFullName(null);
        User saved = userRepository.save(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    public ResponseEntity<?> loginUser(UserDto userDto) {
        if (userDto == null || userDto.getUsername() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid credentials");
        }
        java.util.Optional<User> existing = userRepository.findByUsername(userDto.getUsername());
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
        User user = existing.get();
        if (!user.getPassword().equals(userDto.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
        return ResponseEntity.ok(user);
    }
}