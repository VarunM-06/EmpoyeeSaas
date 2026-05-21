package com.example.employeesaas.Service;


import com.example.employeesaas.model.Employee;
import com.example.employeesaas.model.EmployeeDto;
import com.example.employeesaas.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class employeeService {



    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    private final EmployeeRepo employeeRepo;

    public employeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public  void Delete(Integer id) {
        System.out.println("Trying to delete ID: " + id);
        Employee employee =
                employeeRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Employee not found"));

        employeeRepo.delete(employee);
        System.out.println("Delete completed");
    }

    public void add(Employee employee) {
        employee.setPassword(passwordEncoder.encode(employee.getPassword()));

        employeeRepo.save(employee);

    }

    public List<Employee> getall() {
        return employeeRepo.findAll();
    }

    public String Update(Integer id,Employee employee) {

        Employee employee1=employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        employee1.setDepartment(employee.getDepartment());
        employee1.setName(employee.getName());
        employee1.setRole(employee.getRole());
        employee1.setEmail(employee.getEmail());
        employee1.setJoindate(employee.getJoindate());

        employeeRepo.save(employee1);

        return "updated";
    }

    public List<Employee> Addall(List<Employee> employee) {

        employee.forEach(emp ->

                emp.setPassword(

                        passwordEncoder.encode(
                                emp.getPassword())
                )
        );

        return employeeRepo.saveAll(employee);
    }

    public String Login(String email, String password) {


        try {

            System.out.println("Before authenticate");
            authenticationManager.authenticate(

                    new UsernamePasswordAuthenticationToken(
                            email,
                            password)
            );

            System.out.println("After authenticate");

            return "login successfully";

        } catch (Exception e) {

            e.printStackTrace();

            return e.getClass().getSimpleName();


        }
    }
}
