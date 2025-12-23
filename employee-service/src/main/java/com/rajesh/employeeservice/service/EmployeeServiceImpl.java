package com.rajesh.employeeservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.rajesh.employeeservice.entity.Employee;
import com.rajesh.employeeservice.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository repo;

	@Override
	public Employee addEmployee(Employee emp) {
		return repo.save(emp);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return repo.findAll();
	}

	@Override
	public Employee getEmployeeById(Long id) {
		Optional<Employee> opt = repo.findById(id);
		return opt.orElse(null);
	}

	@Override
	public Employee updateEmployee(Long id, Employee emp) {
		Optional<Employee> opt = repo.findById(id);
		if (opt.isPresent()) {
			Employee exist = opt.get();
			exist.setName(emp.getName());
			exist.setDepartment(emp.getDepartment());
			exist.setSalary(emp.getSalary());
			return repo.save(exist);
		} else {
			return null;
		}
	}

	@Override
	public String deleteEmployee(Long id) {
		if (repo.existsById(id)) {
			repo.deleteById(id);
			return "Deleted employee with id: " + id;
		} else {
			return "Employee not found with id: " + id;
		}
	}
}
