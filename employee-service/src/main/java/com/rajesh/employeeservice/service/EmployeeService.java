package com.rajesh.employeeservice.service;

import java.util.List;

import com.rajesh.employeeservice.entity.Employee;

public interface EmployeeService {
	Employee addEmployee(Employee emp);

	List<Employee> getAllEmployees();

	Employee getEmployeeById(Long id);

	Employee updateEmployee(Long id, Employee emp);

	String deleteEmployee(Long id);
}
