package com.university.studentapp.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.university.studentapp.entity.Student;
import com.university.studentapp.exception.StudentNotFoundException;

@Service
public class StudentService {

    private static Map<Integer, Student> students = new HashMap<>();

    static {
        students.put(1, new Student(1, "Rahul", "CSE"));
        students.put(2, new Student(2, "Anita", "ECE"));
        students.put(3, new Student(3, "Kiran", "Mechanical"));
    }

    public Student getStudentById(int id) {

        if (!students.containsKey(id)) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return students.get(id);
    }
}
