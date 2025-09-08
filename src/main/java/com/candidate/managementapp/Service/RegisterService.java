package com.candidate.managementapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.candidate.managementapp.Repository.RegisterRepository;
import com.candidate.managementapp.Repository.LoginRepository;
import com.candidate.managementapp.model.Login;
import com.candidate.managementapp.model.Register;

@Service
public class RegisterService {

    @Autowired
    private RegisterRepository registerRepository;

    @Autowired
    private LoginRepository loginRepository;

    // Save candidate in both tables
    public Register saveCandidate(Register register) {
        // Check if username exists
        if (registerRepository.findFirstByUsername(register.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists!");
        }

        // Check if email exists
        if (registerRepository.findFirstByEmail(register.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }

        // Save in Register table
        Register savedRegister = registerRepository.save(register);

        // Save only username + password in Login table
        Login login = new Login();
        login.setUsername(savedRegister.getUsername());
        login.setPassword(savedRegister.getPassword()); // ⚠️ Hash passwords in production
        loginRepository.save(login);

        return savedRegister;
    }

    // Check if email exists
    public boolean existsByEmail(String email) {
        return registerRepository.findFirstByEmail(email).isPresent();
    }

    // Find user by username
    public Register findByUsername(String username) {
        return registerRepository.findFirstByUsername(username).orElse(null);
    }

    // Find user by email
    public Register findByEmail(String email) {
        return registerRepository.findFirstByEmail(email).orElse(null);
    }
}
