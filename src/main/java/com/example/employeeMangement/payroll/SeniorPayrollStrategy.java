package com.example.employeeMangement.payroll;

import com.example.employeeMangement.bonus.Bonus;
import com.example.employeeMangement.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class SeniorPayrollStrategy implements PayrollStrategy{
    @Override
    public double calculatePayroll(Employee employee) {
        return employee.getSalary()+ Bonus.wifiBonus+Bonus.foodBonus+Bonus.traveBonus;
    }

    @Override
    public boolean supports(String role) {
        return "Senior".equalsIgnoreCase(role);
    }
}
