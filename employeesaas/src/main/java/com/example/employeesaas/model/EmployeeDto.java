package com.example.employeesaas.model;

import jakarta.persistence.Column;
import lombok.Data;


@Data
public class EmployeeDto {

    private String email;
    private String password;
}
