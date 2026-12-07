
package com.sample.employee.controller;

import com.sample.employee.entity.Employee;
import com.sample.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/{version}/employee")
@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CSRF Token Endpoint
    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(CsrfToken csrfToken) {
        return csrfToken;
    }

    // Add Employee
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addEmployee(
            @Valid @RequestBody Employee employee) {

        Employee employees = employeeService.addEmployee(employee);

        Map<String, Object> map = new HashMap<>();
        map.put("employee", employees);
        map.put("message", "created");
        map.put("code", "201");

        return new ResponseEntity<>(map, HttpStatus.CREATED);
    }

    // Fetch All Employees
    @GetMapping("/fetch-all")
    public ResponseEntity<Map<String, Object>> getEmployee() {

        List<Employee> employees = employeeService.findAll();

        Map<String, Object> map = new HashMap<>();
        map.put("data", employees);
        map.put("message", "Data Retrieved Successfully");
        map.put("code", "200");

        return ResponseEntity.ok(map);
    }

    // Update Employee
    @PutMapping("/update/{id}")
    public ResponseEntity<Map<String, Object>> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        Employee e = employeeService.updateEmployee(id, employee);

        Map<String, Object> map = new HashMap<>();
        map.put("employee", e);
        map.put("message", "Data Updated Successfully");
        map.put("code", "200");

        return ResponseEntity.ok(map);
    }

    // Delete Employee
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        Map<String, Object> map = new HashMap<>();
        map.put("message", "Data Deleted Successfully");
        map.put("code", "200");

        return ResponseEntity.ok(map);
    }
}
