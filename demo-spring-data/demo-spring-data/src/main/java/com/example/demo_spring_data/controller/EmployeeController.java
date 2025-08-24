package com.example.demo_spring_data.controller;

import com.example.demo_spring_data.entity.Employee;
import com.example.demo_spring_data.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // 1. Save Employee
    @PostMapping("/save")
    public Employee saveEmployee(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }

    // 2. Display All Employees
    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    // 3. Display Employee by ID
    @GetMapping("/display/{id}")
    public Optional<Employee> getEmployeeById(@PathVariable String id) {
        return service.getEmployeeById(id);
    }
}
