package com.rajesh.studentservice.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rajesh.studentservice.entity.Student;
import com.rajesh.studentservice.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService s;

	@PostMapping("/postData")
	public Student addSeries(@RequestBody Student student) {
		return s.addStudentServices(student);
	}

	@GetMapping("/GetAllData")
	public List<Student> getAllSeries() {
		return s.getStudentAllSeries();
	}

	@GetMapping("/GetSingleData/{id}")
	public Student getSeriesById(@PathVariable Long id) {
		return s.getStudentById(id);
	}

	@PutMapping("/UpdateData/{id}")
	public Student updateSeries(@PathVariable Long id, @RequestBody Student student) {
		return s.updateStudent(id, student);
	}

	@DeleteMapping("/DeleteSingleData/{id}")
	public String deleteSeries(@PathVariable Long id) {
		return s.deleteStudent(id);
	}
}
