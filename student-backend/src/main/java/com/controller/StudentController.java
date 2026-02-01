package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.model.Student;
import com.repository.StudentRepository;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins="http://localhost:5500")
public class StudentController {
	
	private final StudentRepository repo;
	
	public StudentController(StudentRepository repo) {
		this.repo=repo;
	}
	
	@PostMapping
	public Student addStudent(@RequestBody Student student) {
		return repo.save(student);
	}
	
	@GetMapping
	public List<Student> getAllStudents() {
		return repo.findAll();
	}
	
	@DeleteMapping("/{id}")
	public void deleteStudent(@PathVariable Long id) {
		repo.deleteById(id);
	}
}
