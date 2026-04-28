package com.example.registration.controller;

import com.example.registration.dto.DsaDashboardResponse;
import com.example.registration.dto.StudentRegistrationRequest;
import com.example.registration.dto.StudentResponse;
import com.example.registration.model.Student;
import com.example.registration.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping({"/regiterStudents", "/registerStudents", "/api/students"})
    public ResponseEntity<StudentResponse> registerStudent(@Valid @RequestBody StudentRegistrationRequest request) {
        Student saved = studentService.registerStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(saved));
    }

    @GetMapping("/api/students")
    public List<StudentResponse> getStudents() {
        return studentService.getAllStudents()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/api/students/dsa-dashboard")
    public DsaDashboardResponse getDsaDashboard() {
        return studentService.getDsaDashboard();
    }

    private StudentResponse toResponse(Student saved) {
        return new StudentResponse(
                saved.getId(),
                saved.getName(),
                saved.getDob(),
                saved.getGender(),
                saved.getCourse(),
                saved.getEmail(),
                saved.getFavoriteDsaTopic(),
                saved.getProblemsSolved()
        );
    }
}
