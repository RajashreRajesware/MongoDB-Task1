package com.example.demo_mongoDBTask1.entity;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection="employees")
public class Employee {

    @Id
    private String employeeId;
    @NotEmpty(message = "Name can't b empty")
    private String employeeName;
    @NotEmpty(message = "Email can't b empty")
    @Indexed(unique = true)
    private String employeeEmail;
    @NotEmpty(message = "Location can't b empty")
    private String employeeLocation;

}


