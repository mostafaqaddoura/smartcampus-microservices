package com.iug.smartcampus.userservice.service;

import com.iug.smartcampus.userservice.model.User;
import com.iug.smartcampus.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for User operations.
 * Contains all business logic for managing users.
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /** Retrieve all users from the database */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /** Find a user by their database ID */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /** Find a user by their unique student ID */
    public Optional<User> getUserByStudentId(String studentId) {
        return userRepository.findByStudentId(studentId);
    }

    /** Get all users with a specific role (STUDENT or ADMIN) */
    public List<User> getUsersByRole(String role) {
        return userRepository.findByRole(role);
    }

    /** Create a new user after checking for duplicates */
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered: " + user.getEmail());
        }
        if (userRepository.existsByStudentId(user.getStudentId())) {
            throw new RuntimeException("Student ID already exists: " + user.getStudentId());
        }
        return userRepository.save(user);
    }

    /** Update an existing user's details */
    public User updateUser(Long id, User updatedUser) {
        User existing = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        existing.setName(updatedUser.getName());
        existing.setEmail(updatedUser.getEmail());
        existing.setDepartment(updatedUser.getDepartment());
        existing.setRole(updatedUser.getRole());
        return userRepository.save(existing);
    }

    /** Delete a user by ID */
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
}
