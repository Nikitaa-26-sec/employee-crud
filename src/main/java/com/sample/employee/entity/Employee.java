
package com.sample.employee.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message="First Name Field is Missing")
    private String firstName;

    @Column(nullable = false)
    @NotBlank(message="Department Field is Missing")
    private String dept;

    @Column(nullable = false, unique = true)
    @Email(message="Enter a valid email address")
    @NotBlank(message="Email Field is Missing")
    private String email;

    public Employee(String firstName, String dept, String email) {
        this.firstName = firstName;
        this.dept = dept;
        this.email = email;
    }
}
