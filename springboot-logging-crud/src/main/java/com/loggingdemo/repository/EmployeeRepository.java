package com.loggingdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loggingdemo.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
}
