package com.example.employeeMangement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {
    @Id
    private int id;
    private String name;
    private String department;
    private double salary;
    private String role;
    private LocalDate hireDate;


}
