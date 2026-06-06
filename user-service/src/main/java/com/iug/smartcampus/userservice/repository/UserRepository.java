package com.iug.smartcampus.userservice.repository;

import com.iug.smartcampus.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for User entity.
 * Spring Data JPA auto-generates all CRUD operations.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByStudentId(String studentId);
    List<User> findByRole(String role);
    List<User> findByDepartment(String department);
    boolean existsByEmail(String email);
    boolean existsByStudentId(String studentId);
}
