package com.example.employee_api.controller;

import com.example.employee_api.model.Employee;
import com.example.employee_api.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController
{
//    @GetMapping("/employee")
//    public String getEmployee(){
//        return "Hi i am working";
//    }
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }
//    @GetMapping("/employee")
//    public Employee getEmployee(){
//        return employeeService.getEmployee();
//    }

    @GetMapping("/employee")
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployees();
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }

    @PostMapping("/employee")
    public Employee setEmployee(@RequestBody Employee employe){
        return  employeeService.addEmployee(employe);
    }

    @PutMapping("/employee/{id}")

    public Employee updateEmp(@PathVariable Long id, @RequestBody Employee employe){
        return employeeService.updateEmployee(id,employe);
    }

    @DeleteMapping("/employee/{id}")
    public String deleteEmp(@PathVariable Long id){
        boolean delete = employeeService.deleteEmp(id);
        if(delete){
            return "oh there";
        }
        return "No";
    }
}