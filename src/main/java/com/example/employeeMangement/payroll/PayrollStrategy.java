package com.example.employeeMangement.payroll;

import com.example.employeeMangement.model.Employee;

public interface PayrollStrategy {
    double calculatePayroll(Employee employee);
    boolean supports(String role);
}
