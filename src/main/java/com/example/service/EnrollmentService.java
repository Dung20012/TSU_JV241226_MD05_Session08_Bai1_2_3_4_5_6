package com.example.service;

import com.example.entity.Course;
import com.example.entity.Enrollment;
import com.example.entity.User;
import com.example.repository.CourseRepository;
import com.example.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public Enrollment registerCourse(User user, Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + courseId));

        // Check nếu user đã đăng ký
        boolean alreadyRegistered = enrollmentRepository.findByUser(user)
                .stream()
                .anyMatch(e -> e.getCourse().getId().equals(courseId));

        if (alreadyRegistered) {
            throw new IllegalArgumentException("You have already registered for this course");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setCourse(course);
        enrollment.setCreatedDate(LocalDate.now());

        return enrollmentRepository.save(enrollment);
    }

    public List<Course> getRegisteredCourses(User user) {
        return enrollmentRepository.findByUser(user)
                .stream()
                .map(Enrollment::getCourse)
                .collect(Collectors.toList());
    }
}
