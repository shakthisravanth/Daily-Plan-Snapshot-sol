package com.service;

import com.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        students.add(new Student(1, "Ravi", 21));
        students.add(new Student(2, "Aisha", 20));
        students.add(new Student(3, "Kumar", 22));

        return students;
    }
}
