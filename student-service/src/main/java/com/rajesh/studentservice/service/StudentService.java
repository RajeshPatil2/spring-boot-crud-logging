package com.rajesh.studentservice.service;

import java.util.List;

import com.rajesh.studentservice.entity.Student;

public interface StudentService {
    Student addStudentServices(Student student);
    List<Student> getStudentAllSeries();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    String deleteStudent(Long id);
}
