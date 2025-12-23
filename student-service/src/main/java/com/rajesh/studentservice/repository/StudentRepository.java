package com.rajesh.studentservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rajesh.studentservice.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
