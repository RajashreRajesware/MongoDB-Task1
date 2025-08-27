package com.example.demo_mongoDBTask1.service;

import com.example.demo_mongoDBTask1.entity.Employee;
import com.example.demo_mongoDBTask1.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
    return employeeRepository.findAll();
    }



    public Optional<Employee> getEmployeeById(String id) {
        return employeeRepository.findById(id);
    }

}
