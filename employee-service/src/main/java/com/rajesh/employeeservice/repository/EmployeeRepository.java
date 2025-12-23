package com.rajesh.employeeservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rajesh.employeeservice.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
