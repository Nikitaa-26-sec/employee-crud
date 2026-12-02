
package com.example.employeeclient.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Employeeclientservice {

    private final RestClient restClient;

    public Employeeclientservice(RestClient restClient) {
        this.restClient = restClient;
    }


    public String getEmployees() {
        String response = restClient.get()
                .uri("http://localhost:9090/v1/employee/fetch-all")
                .retrieve()
                .body(String.class);

        return response;
    }
}