package com.university.skill9.controller;

import com.university.skill9.exception.InvalidInputException;
import com.university.skill9.exception.StudentNotFoundException;
import com.university.skill9.model.Student;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
@Validated
public class StudentController {

    private static final List<Student> STUDENTS = List.of(
            new Student(1L, "John Doe"),
            new Student(2L, "Jane Smith"),
            new Student(3L, "Bob Johnson"),
            new Student(4L, "Alice Brown"),
            new Student(5L, "Charlie Wilson")
    );

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable @Positive Long id) {
        if (id <= 0 || id > 10) {  // Invalid range
            throw new InvalidInputException("Invalid student ID: " + id + ". ID must be between 1 and 10.");
        }
        Optional<Student> student = STUDENTS.stream().filter(s -> s.id().equals(id)).findFirst();
        return student.orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found."));
    }
}

