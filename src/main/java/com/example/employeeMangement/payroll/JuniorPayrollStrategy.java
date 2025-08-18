package com.example.employeeMangement.payroll;

import com.example.employeeMangement.bonus.Bonus;
import com.example.employeeMangement.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class JuniorPayrollStrategy implements PayrollStrategy{
    @Override
    public double calculatePayroll(Employee employee) {
        return employee.getSalary()+ Bonus.foodBonus+Bonus.wifiBonus;
    }

    @Override
    public boolean supports(String role) {
        return "Junior".equalsIgnoreCase(role);
    }
}
