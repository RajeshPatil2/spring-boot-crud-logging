package com.rajesh.studentservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rajesh.studentservice.entity.Student;
import com.rajesh.studentservice.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository repo;

	@Override
	public Student addStudentServices(Student student) {

		return repo.save(student);
	}

	@Override
	public List<Student> getStudentAllSeries() {

		return repo.findAll();
	}

	@Override
	public Student getStudentById(Long id) {

		Optional<Student> opt = repo.findById(id);
		return opt.orElse(null);
	}

	@Override
	public Student updateStudent(Long id, Student student) {

		Optional<Student> opt = repo.findById(id);

		if (opt.isPresent()) {
			Student s = opt.get();
			s.setName(student.getName());
			s.setAge(student.getAge());
			s.setEmail(student.getEmail());
			return repo.save(s);
		} else {
			return null;
		}
	}

	@Override
	public String deleteStudent(Long id) {
		if (repo.existsById(id)) {
			repo.deleteById(id);
			return "Deleted student with id: " + id;
		} else {
			return "Student not found with id: " + id;
		}
	}

}
