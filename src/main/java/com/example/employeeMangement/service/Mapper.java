package com.example.employeeMangement.service;

import com.example.employeeMangement.model.Employee;
import com.example.employeeMangement.dto.EmployeeDto;

public class Mapper {
  public static EmployeeDto EmployeeToDto (Employee employee){
      EmployeeDto employeeDto=new EmployeeDto();
      employeeDto.setId(employee.getId());
      employeeDto.setName(employee.getName());
      employeeDto.setDepartment(employee.getDepartment());
      return employeeDto;
  }
}
