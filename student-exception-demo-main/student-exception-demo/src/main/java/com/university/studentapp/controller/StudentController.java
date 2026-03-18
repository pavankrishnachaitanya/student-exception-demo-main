package com.university.studentapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.university.studentapp.exception.InvalidInputException;
import com.university.studentapp.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/student/{id}")
    public com.university.studentapp.entity.Student getStudent(@PathVariable("id") String id) {

        try {
            int studentId = Integer.parseInt(id);
            return service.getStudentById(studentId);
        } 
        catch (NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number");
        }
    }
}
