package com.app.springboot.controller;
import com.app.springboot.entity.Student;
import com.app.springboot.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/students")
public class StudentController {
	@Autowired
	private StudentService service;
	@PostMapping
	public Student createStudent(@RequestBody Student student) {
		return service.saveStudent(student);
	}
	@GetMapping
	public List<Student> getAllStudents() {
		return service.getAllStudents();
	}
	@GetMapping("/{id}")
	public Optional<Student> getStudentById(@PathVariable Long id) {
		return service.getStudentById(id);
	}
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
		return service.updateStudent(id, student);
	}
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		service.deleteStudent(id);
		return "Student with ID " + id + " deleted successfully.";
	}
}