
package com.controller;

import com.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class StudentController {

	@GetMapping("/students")
	public Student getStudent() {
		return new Student(1, "Ravi", 21);
	}
}