package org.example.Learning.service;

import org.example.Learning.model.EmployeeEntity;
import org.example.Learning.repository.EmployeeRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class EmployeeUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    public EmployeeUserDetailsService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String emailAddress) throws UsernameNotFoundException {
        return employeeRepository.findByEmailAddress(emailAddress)
                .orElseThrow(() -> new UsernameNotFoundException("Employee not found with email: " + emailAddress));
    }
}
