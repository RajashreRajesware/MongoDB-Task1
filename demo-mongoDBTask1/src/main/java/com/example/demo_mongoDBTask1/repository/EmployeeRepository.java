package com.example.demo_mongoDBTask1.repository;

import com.example.demo_mongoDBTask1.entity.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface EmployeeRepository extends MongoRepository<Employee,String> {
//    Optional<Employee> findByEmployeeEmail(String employeeEmail);
}

