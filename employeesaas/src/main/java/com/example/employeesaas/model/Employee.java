package com.example.employeesaas.model;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
public class Employee {

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private Integer Id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private String phone;
    private BigDecimal salary;
    private LocalDate joindate;
    private String department;

    @Enumerated(EnumType.STRING)
    private Role role;

}
