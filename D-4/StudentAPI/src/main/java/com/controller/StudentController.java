package com.controller;

import com.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    @GetMapping("/students")
    public List<Student> getStudents() {

        List<Student> students = new ArrayList<>();

        students.add(new Student(1, "Ravi", 21));
        students.add(new Student(2, "Aisha", 20));
        students.add(new Student(3, "Kumar", 22));

        return students;
    }
}
