package com.rajesh.employeeservice.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rajesh.employeeservice.entity.Employee;
import com.rajesh.employeeservice.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService s;

	@PostMapping("/postData")
	public Employee addEmployee(@RequestBody Employee emp) {
		return s.addEmployee(emp);
	}

	@GetMapping("/GetAllData")
	public List<Employee> getAllEmployees() {
		return s.getAllEmployees();
	}

	@GetMapping("/GetSingleData/{id}")
	public Employee getEmployeeById(@PathVariable Long id) {
		return s.getEmployeeById(id);
	}

	@PutMapping("/UpdateData/{id}")
	public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee emp) {
		return s.updateEmployee(id, emp);
	}

	@DeleteMapping("/DeleteSingleData/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		return s.deleteEmployee(id);
	}
}
