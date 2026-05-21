package com.example.employeesaas.SecurityConfigController;



import com.example.employeesaas.Service.CustomUserDetails;
import com.example.employeesaas.Service.userDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Autowired
    private userDetailService userDetailService;




    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        return http

                .csrf(csrf -> csrf.disable())
                .authenticationProvider(
                        authenticationProvider())

                .authorizeHttpRequests(auth -> auth



//                                .anyRequest()
//                                .permitAll()
                        .requestMatchers(

                                "/Controller/Login",
                                "/Controller/Bulk")
                        .permitAll()
                        .anyRequest()
                        .authenticated()
                )

                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){

//        return NoOpPasswordEncoder.getInstance();
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationProvider
    authenticationProvider(){

        DaoAuthenticationProvider
                provider =
                new DaoAuthenticationProvider(userDetailService);


        provider.setPasswordEncoder(
                passwordEncoder());

        return provider;
    }
    @Bean
    public AuthenticationManager
    authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config
                .getAuthenticationManager();
    }
}