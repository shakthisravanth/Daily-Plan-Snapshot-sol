package com.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.model.Student;
import com.service.StudentService;

@RestController
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping("/students")
	public List<Student> getAllStudents() {
		return studentService.getAllStudents();
	}

	@PostMapping("/students")
	public Student addStudent(@RequestBody Student student) {
		return studentService.addStudent(student);
	}

	@GetMapping("/students/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable int id) {
		Student student = studentService.getStudentById(id);

		if (student == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(student);
	}

	@PutMapping("/students/{id}")
	public Student updateStudent(@PathVariable int id,@RequestBody Student student) {

		return studentService.updateStudent(id, student);
	}

	@DeleteMapping("/students/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable int id) {
		boolean deleted = studentService.deleteStudent(id);
	
		if (!deleted) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Student deleted successfully");
	}

}