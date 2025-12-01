package com.example.week6.service.impl;

import com.example.week6.dto.EmployeeDTO;
import com.example.week6.entity.Employee;
import com.example.week6.repository.EmployeeRepository;
import com.example.week6.service.EmployeeService;
import com.example.week6.exception.ResourceNotFoundException;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    @Override
    public Employee addEmployee(EmployeeDTO dto) {
        Employee emp = new Employee(dto.getName(), dto.getEmail(), dto.getAge());
        return repo.save(emp);
    }

    @Override
    public Employee updateEmployee(Long id, EmployeeDTO dto) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setAge(dto.getAge());
        return repo.save(emp);
    }

    @Override
    public Employee getEmployee(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        repo.delete(emp);
    }
}
