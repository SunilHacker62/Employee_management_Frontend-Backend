package com.example.employee.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee addEmployee(Employee emp) {

        if (emp.getDesignation() == null) {
            throw new RuntimeException("Designation is required");
        }

        switch (emp.getDesignation()) {
            case "Programmer":
                emp.setSalary(20000);
                break;
            case "Tester":
                emp.setSalary(15000);
                break;
            case "Project Manager":
                emp.setSalary(25000);
                break;
            default:
                throw new RuntimeException("Invalid designation");
        }

        return repo.save(emp);
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public void updateSalary(Long id, double salary) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setSalary(salary);
        repo.save(emp);
    }

    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }
}