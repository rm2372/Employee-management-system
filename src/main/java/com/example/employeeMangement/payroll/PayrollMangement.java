package com.example.employeeMangement.payroll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PayrollMangement {
    @Autowired
    List<PayrollStrategy> payrollStrategies;
    public PayrollStrategy getStrategy(String role){
        return  payrollStrategies.stream().filter(payrollStrategy -> payrollStrategy.supports(role)).findFirst().orElse(new DefaultStrategy());

    }

}
