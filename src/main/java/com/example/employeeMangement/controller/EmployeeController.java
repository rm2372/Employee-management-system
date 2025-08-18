package com.example.employeeMangement.controller;
import com.example.employeeMangement.model.Employee;
import com.example.employeeMangement.dto.EmployeeDto;
import com.example.employeeMangement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<String> createEmployee(@RequestBody Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Employee cannot be null!");
        return ResponseEntity.status(HttpStatus.CREATED).body((employeeService.addEmployee(employee)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable int id) {
        if (id <= 0) throw new IllegalArgumentException("Employee id cannot be negative or zero");
        return ResponseEntity.ok(employeeService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateEmployeeWithId(@PathVariable int id, @RequestBody Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Employee cannot be null!");
        return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable int id) {
        if (id <= 0) throw new IllegalArgumentException("Employee Id cannot be negative!");
        return ResponseEntity.ok(employeeService.deleteById(id));
    }

    @GetMapping("/list")
    public ResponseEntity<List<EmployeeDto>> getEmployeeList() {
        if (employeeService.getList() == null) throw new IllegalArgumentException("No Employee is there");
        return ResponseEntity.ok(employeeService.getList());
    }

    @GetMapping("/payroll")
    public ResponseEntity<Double> calculateTotalPayroll() {
        return ResponseEntity.ok(employeeService.calculateTotalPayroll());
    }

    @GetMapping("/department/{departmentName}/average-salary")
    public ResponseEntity<?> getAverageSalaryperDepartment(@PathVariable String departmentName) {
        if (departmentName == null) return ResponseEntity.badRequest().body("deparment cannot be null");
        return ResponseEntity.ok(employeeService.calculateAverageSalaryByDepartment(departmentName));

    }

    @GetMapping("/grouped-by-department")
    public ResponseEntity<Map<String, List<Employee>>> getEmployeeGroupedByDepartment() {
return ResponseEntity.ok(employeeService.getEmployeesGroupedByDepartment());
    }

    @GetMapping("/top-salaries/{n}")
    public ResponseEntity<List<Employee>> getTopNHighestPaidEmployees(@PathVariable int n){
        return ResponseEntity.ok(employeeService.getTopNHighestPaidEmployees(n));
    }
    @GetMapping("/payroll/job-title/{jobTitle}")
    public ResponseEntity<Double> calculatePayrollByJobTitle(@PathVariable String jobTitle){
        return ResponseEntity.ok(employeeService.calculatePayrollByJobTitle(jobTitle));
    }
    @GetMapping("/hired-in-last/{months}")
    public ResponseEntity<List<Employee>> findEmployeesHiredInLastNMonths(@PathVariable int months){
        return ResponseEntity.ok(employeeService.findEmployeesHiredInLastNMonths(months));
    }
}



