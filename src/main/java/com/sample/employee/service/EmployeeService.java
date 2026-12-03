package com.sample.employee.service;


import com.sample.employee.entity.Employee;
import com.sample.employee.repository.EmployeeRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;  //creating a variable
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;  //constructor creation
    }
    public Employee updateEmployee(Long id, Employee employee) {
        employee.setId(id);
        return employeeRepository.save(employee);
    }
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

}

