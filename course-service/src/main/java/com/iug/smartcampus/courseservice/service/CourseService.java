package com.iug.smartcampus.courseservice.service;

import com.iug.smartcampus.courseservice.model.Course;
import com.iug.smartcampus.courseservice.model.Enrollment;
import com.iug.smartcampus.courseservice.repository.CourseRepository;
import com.iug.smartcampus.courseservice.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Business logic for courses and enrollments.
 * Enforces capacity limits and prevents duplicate enrollments.
 */
@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    // --- Course Operations ---

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Optional<Course> getCourseByCode(String code) {
        return courseRepository.findByCourseCode(code);
    }

    public List<Course> getCoursesByDepartment(String department) {
        return courseRepository.findByDepartment(department);
    }

    public Course createCourse(Course course) {
        if (courseRepository.existsByCourseCode(course.getCourseCode())) {
            throw new RuntimeException("Course code already exists: " + course.getCourseCode());
        }
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course updated) {
        Course existing = courseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found: " + id));
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setCreditHours(updated.getCreditHours());
        existing.setMaxCapacity(updated.getMaxCapacity());
        existing.setInstructorName(updated.getInstructorName());
        return courseRepository.save(existing);
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found: " + id);
        }
        courseRepository.deleteById(id);
    }

    // --- Enrollment Operations ---

    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    public Enrollment enrollStudent(String studentId, Long courseId) {
        // Check if already enrolled
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new RuntimeException("Student " + studentId + " is already enrolled in course " + courseId);
        }

        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));

        // Check capacity
        long currentCount = enrollmentRepository.countByCourseIdAndStatus(courseId, "ENROLLED");
        if (currentCount >= course.getMaxCapacity()) {
            throw new RuntimeException("Course " + course.getCourseCode() + " is at full capacity");
        }

        Enrollment enrollment = new Enrollment(studentId, course);
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment dropCourse(String studentId, Long courseId) {
        Enrollment enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
            .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollment.setStatus("DROPPED");
        return enrollmentRepository.save(enrollment);
    }
}
