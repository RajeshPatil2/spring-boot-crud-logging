package com.loggingdemo.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.loggingdemo.entity.Employee;
import com.loggingdemo.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

	private final EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}

	public Employee save(Employee emp) {
		logger.info("Saving employee: {}", emp.getName());
		return repository.save(emp);
	}

	public List<Employee> getAll() {
		logger.debug("Fetching all employees");
		return repository.findAll();
	}

	public void delete(Long id) {
		logger.warn("Deleting employee with id {}", id);
		repository.deleteById(id);
	}
}
