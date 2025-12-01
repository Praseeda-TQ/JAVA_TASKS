package com.example.week6.service;

import com.example.week6.dto.EmployeeDTO;
import com.example.week6.entity.Employee;
import java.util.List;

public interface EmployeeService {

    Employee addEmployee(EmployeeDTO dto);

    Employee updateEmployee(Long id, EmployeeDTO dto);

    Employee getEmployee(Long id);

    List<Employee> getAllEmployees();

    void deleteEmployee(Long id);
}
