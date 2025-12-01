package com.example.week6.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.week6.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
