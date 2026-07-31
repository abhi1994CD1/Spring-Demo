package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import com.example.demo.exception.DuplicateResourceException;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee createEmployee(Employee employee) {

        if (repository.existsByEmail(employee.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        return repository.save(employee);
    }
}
