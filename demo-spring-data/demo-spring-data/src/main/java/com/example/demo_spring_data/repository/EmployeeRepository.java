package com.example.demo_spring_data.repository;

import com.example.demo_spring_data.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
}
