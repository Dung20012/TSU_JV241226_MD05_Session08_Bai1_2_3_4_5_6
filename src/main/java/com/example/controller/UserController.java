package com.example.controller;

import com.example.dto.RegisterRequest;
import com.example.entity.Course;
import com.example.entity.User;
import com.example.service.EnrollmentService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/profile") // chỉ USER được truy cập
public class UserController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private UserService userService;

    // POST /user/enrollments/register
    @PostMapping("/enrollments/register")
    public ResponseEntity<?> registerCourse(
            @AuthenticationPrincipal User currentUser,
            @RequestParam Long courseId
    ) {
        try {
            return ResponseEntity.ok(enrollmentService.registerCourse(currentUser, courseId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET /user/myCourses
    @GetMapping("/myCourses")
    public ResponseEntity<?> getMyCourses(@AuthenticationPrincipal User currentUser) {
        List<Course> courses = enrollmentService.getRegisteredCourses(currentUser);
        return ResponseEntity.ok(courses);
    }

    // PUT /user/updatePassword
    @PutMapping("/updatePassword")
    public ResponseEntity<?> updatePassword(
            @AuthenticationPrincipal User currentUser,
            @RequestParam String oldPassword,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword
    ) {
        try {
            userService.updatePassword(currentUser, oldPassword, newPassword, confirmPassword);
            return ResponseEntity.ok("Password updated successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
