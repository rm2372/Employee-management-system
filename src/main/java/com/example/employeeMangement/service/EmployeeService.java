package com.example.employeeMangement.service;
import com.example.employeeMangement.model.Employee;
import com.example.employeeMangement.exception.EmployeeNotFoundException;
import com.example.employeeMangement.dto.EmployeeDto;
import com.example.employeeMangement.payroll.PayrollMangement;
import com.example.employeeMangement.payroll.PayrollStrategy;
import com.example.employeeMangement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private PayrollMangement payrollMangement;

    public String addEmployee(Employee employee) {
        employeeRepository.save(employee);
        return "Employee is added";
    }

    public String updateEmployee(int id,Employee employee) {
        Optional<Employee> optionalEmployee=employeeRepository.findById(id);
        if(optionalEmployee.isPresent()){
            employee.setId(id);
            employeeRepository.saveAndFlush(employee);
            return "Employee is updated";}
            else{
                throw new EmployeeNotFoundException("Employee does not exist");
            }
        }


    public EmployeeDto getById(int id) {
        return Mapper.EmployeeToDto(employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee with this particular " + id + " does not exist")));
    }

    public String deleteById(int id) {
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException("Cannot delete. Employee not found with ID: " + id);
        }
        employeeRepository.deleteById(id);
        return "Employee with id "+ id+" does not exist";
    }
    public List<EmployeeDto> getList(){
      return   employeeRepository.findAll().stream().map(Mapper::EmployeeToDto).toList();
    }
    public double calculateTotalPayroll(){
        List<Employee> employees=employeeRepository.findAll();
        return  employees.stream().mapToDouble(employee->
        {
            PayrollStrategy payrollStrategy=payrollMangement.getStrategy(employee.getRole());
            return payrollStrategy.calculatePayroll(employee);}).sum();
    }
    public double calculateAverageSalaryByDepartment(String departmentName){
        List<Employee> employeeList=employeeRepository.findAll();
        return employeeList.stream().filter(employee -> employee.getDepartment().equalsIgnoreCase(departmentName)).mapToDouble(employee->{
            PayrollStrategy payrollStrategy=payrollMangement.getStrategy(employee.getRole());
            return payrollStrategy.calculatePayroll(employee);}).average().orElseThrow(() -> new IllegalArgumentException("Salary does not exits"));
    }
    public Map<String,List<Employee>> getEmployeesGroupedByDepartment(){
       return employeeRepository.findAll().stream().collect(Collectors.groupingBy(Employee::getDepartment));
    }

    public List<Employee>  getTopNHighestPaidEmployees(int n){
        if(n> (long) employeeRepository.findAll().size() || n<=0) throw new IllegalArgumentException("N cannot be greater than length of list or zero/less than zero");
        return employeeRepository.findAll().stream().sorted((a,b)->Double.compare(b.getSalary(),a.getSalary())).limit(n).toList();
    }

    public double calculatePayrollByJobTitle(String jobTitle){
        if(jobTitle==null)throw new IllegalArgumentException("Job title cannot be null");
        List<Employee> employeeList=employeeRepository.findAll();
        return employeeList.stream().filter(employee -> employee.getRole().equalsIgnoreCase(jobTitle)).mapToDouble(employee->{
            PayrollStrategy payrollStrategy=payrollMangement.getStrategy(employee.getRole());
            return payrollStrategy.calculatePayroll(employee);}).sum();
    }

    public List<Employee> findEmployeesHiredInLastNMonths(int months){
        if(months<=0) throw new IllegalArgumentException("Months cannot be zero or negative");
        LocalDate validDate=LocalDate.now().minusMonths(months);
        return employeeRepository.findAll().stream().filter(employee -> employee.getHireDate() != null && employee.getHireDate().isAfter(validDate)).toList();
    }
}