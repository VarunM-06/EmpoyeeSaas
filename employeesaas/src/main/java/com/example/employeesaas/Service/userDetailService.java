package com.example.employeesaas.Service;

import com.example.employeesaas.model.Employee;
import com.example.employeesaas.repo.EmployeeRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class userDetailService implements UserDetailsService {

    private EmployeeRepo employeeRepo;
    public userDetailService(
            EmployeeRepo employeeRepo){

        this.employeeRepo =
                employeeRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Employee employee=employeeRepo.findByEmail(email).orElseThrow(()->new RuntimeException("not found any email"));
        System.out.println(
                "DB Password = "
                        + employee.getPassword());

        return new CustomUserDetails(employee);
    }
}
