package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.exception.InvalidPercentageException;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	// 1. create
	public Employee createEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	// 2. display all
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	// 2. display one
	public Employee getEmployeeByName(String name) {
		return employeeRepository.findByName(name)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found: " + name));
	}

	// 3. raise salary
	public Employee raiseSalary(String name, double percentage) {
		if (percentage < 1 || percentage > 10) {
			throw new InvalidPercentageException("Percentage must be between 1 and 10");
		}
		Employee employee = employeeRepository.findByName(name)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with name: " + name));
		double currentSalary = employee.getSalary();
		double newSalary = currentSalary + (currentSalary * percentage / 100);
		employee.setSalary(newSalary);
		return employeeRepository.save(employee);
	}
}