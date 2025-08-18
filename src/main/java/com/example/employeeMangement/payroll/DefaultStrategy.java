package com.example.employeeMangement.payroll;

import com.example.employeeMangement.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class DefaultStrategy implements  PayrollStrategy{
    @Override
    public double calculatePayroll(Employee employee) {
        return employee.getSalary();
    }

    @Override
    public boolean supports(String role) {
        return false;
    }
}
