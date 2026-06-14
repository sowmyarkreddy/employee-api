package com.example.employee_api.service;

import com.example.employee_api.model.Employee;
import com.example.employee_api.repository.EmployeeRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

//    public Employee getEmployee(){
//        return new Employee(1,"Sowmya","IT");
//    }

//    private List<Employee> employee;
//
//    @PostConstruct
//    public void init() {
//        employee = new ArrayList<>();
//
//        employee.add(new Employee(1L, "sowmya", "HR"));
//        employee.add(new Employee(2L, "kk", "vr"));
//    }
//
//    public List<Employee> getAllEmployees() {
//        return employee;
//    }
//
//    public Employee getEmployeeById(Long id) {
//        return getAllEmployees().stream()
//                .filter(employee -> employee.getId().equals(id)) // works if getId() returns Long
//                .findFirst()
//                .orElse(null);
//    }
//
//    public Employee addEmployee(Employee employe) {
//        employee.add(employe);
//        return employe;
//    }
//
//    public Employee updateEmployee(Long id, Employee empup) {
//
//        for (Employee emp : employee) {
//
//            if (emp.getId().equals(id)) {
//                emp.setName(empup.getName());
//                emp.setDepartment(empup.getDepartment());
//                return emp;
//            }
//
//
//        }
//        return null;
//    }
//
//    public boolean deleteEmp(Long id){
//
//        return employee.removeIf(emp -> emp.getId().equals(id));
//    }

   private final EmployeeRepository employeeRepository;

   public  EmployeeService(EmployeeRepository employeeRepository){
       this.employeeRepository=employeeRepository;
   }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee addEmployee(Employee employe) {

        return employeeRepository.save(employe);
    }

    public Employee updateEmployee(Long id, Employee empup) {

        Employee emp = employeeRepository.findById(id).orElse(null);

        if(emp == null){
            return null;
        }

        emp.setDepartment(empup.getDepartment());
        emp.setName(empup.getName());
        return employeeRepository.save(emp);
   }

    public boolean deleteEmp(Long id){

        if (!employeeRepository.existsById(id)) {
            return false;
        }

        employeeRepository.deleteById(id);

        return true;
    }
}