package com.app.springboot.service;
import com.app.springboot.entity.Student;
import com.app.springboot.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class StudentService {
	@Autowired
	private StudentRepository repository;
	public Student saveStudent(Student student) {
		return repository.save(student);
	}
	public List<Student> getAllStudents() {
		return repository.findAll();
	}
	public Optional<Student> getStudentById(Long id) {
		return repository.findById(id);
	}
	public Student updateStudent(Long id, Student studentDetails) {
		Student student = repository.findById(id).orElseThrow();
		student.setName(studentDetails.getName());
		student.setEmail(studentDetails.getEmail());
		return repository.save(student);
	}
	public void deleteStudent(Long id) {
		repository.deleteById(id);
	}
}