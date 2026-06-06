package com.iug.smartcampus.courseservice.repository;

import com.iug.smartcampus.courseservice.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCourseCode(String courseCode);
    List<Course> findByDepartment(String department);
    List<Course> findByInstructorName(String instructorName);
    boolean existsByCourseCode(String courseCode);
}
