package com.example.employeesaas.Controler;


import com.example.employeesaas.Service.employeeService;
import com.example.employeesaas.model.Employee;
import com.example.employeesaas.model.EmployeeDto;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Controller")
public class EmployeeController {



    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private employeeService employeeService;
    @PostMapping("/Employee")
    public void createEmployee(@RequestBody Employee employee){
        employeeService.add(employee);
    }

    @GetMapping
    public List<Employee> Getall(){
        return employeeService.getall();
    }

    @DeleteMapping("/{id}")
    public void DeleteEmployee(@PathVariable Integer id){
        employeeService.Delete(id);
    }

    @PutMapping("/{id}")
    public String Update(@PathVariable Integer id,@RequestBody Employee employee){
        return employeeService.Update(id,employee);
    }

    @PostMapping("/Bulk")
    public List<Employee> addallatOnce(@RequestBody List<Employee> employee){
        return employeeService.Addall(employee);
    }


   @PostMapping("/Login")
    public String Login(@RequestParam String email, @RequestParam String password){


       System.out.println("Login hit");

        return employeeService.Login(email,password);

   }




}
