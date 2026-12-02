
package com.example.employeeclient.controller;

import com.example.employeeclient.service.Employeeclientservice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee-client")
public class Restclientcontroller {

    private final Employeeclientservice employeeClientService;
    public Restclientcontroller(Employeeclientservice employeeClientService) {
        this.employeeClientService = employeeClientService;
    }

    @GetMapping("/fetch-all")
    public String getEmployees() {
        return employeeClientService.getEmployees();
    }
}
