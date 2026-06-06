package com.iug.smartcampus.courseservice.controller;

import com.iug.smartcampus.courseservice.model.Course;
import com.iug.smartcampus.courseservice.model.Enrollment;
import com.iug.smartcampus.courseservice.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller exposing course and enrollment endpoints.
 * Base path: /api/courses and /api/enrollments
 */
@RestController
@CrossOrigin(origins = "*")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // === COURSE ENDPOINTS ===

    @GetMapping("/api/courses")
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/api/courses/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/api/courses/code/{code}")
    public ResponseEntity<Course> getCourseByCode(@PathVariable String code) {
        return courseService.getCourseByCode(code)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/api/courses/department/{dept}")
    public ResponseEntity<List<Course>> getCoursesByDepartment(@PathVariable String dept) {
        return ResponseEntity.ok(courseService.getCoursesByDepartment(dept));
    }

    @PostMapping("/api/courses")
    public ResponseEntity<?> createCourse(@Valid @RequestBody Course course) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(courseService.createCourse(course));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/api/courses/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @Valid @RequestBody Course course) {
        try {
            return ResponseEntity.ok(courseService.updateCourse(id, course));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/api/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // === ENROLLMENT ENDPOINTS ===

    @GetMapping("/api/enrollments/student/{studentId}")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByStudent(@PathVariable String studentId) {
        return ResponseEntity.ok(courseService.getEnrollmentsByStudent(studentId));
    }

    @GetMapping("/api/enrollments/course/{courseId}")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getEnrollmentsByCourse(courseId));
    }

    @PostMapping("/api/enrollments")
    public ResponseEntity<?> enrollStudent(@RequestBody Map<String, Object> body) {
        try {
            String studentId = (String) body.get("studentId");
            Long courseId = Long.valueOf(body.get("courseId").toString());
            Enrollment enrollment = courseService.enrollStudent(studentId, courseId);
            return ResponseEntity.status(HttpStatus.CREATED).body(enrollment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/api/enrollments/drop")
    public ResponseEntity<?> dropCourse(@RequestBody Map<String, Object> body) {
        try {
            String studentId = (String) body.get("studentId");
            Long courseId = Long.valueOf(body.get("courseId").toString());
            Enrollment enrollment = courseService.dropCourse(studentId, courseId);
            return ResponseEntity.ok(enrollment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
