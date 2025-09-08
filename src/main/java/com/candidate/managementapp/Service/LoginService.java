package com.candidate.managementapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.candidate.managementapp.Repository.LoginRepository;
import com.candidate.managementapp.model.Login;

@Service
public class LoginService {

    @Autowired
    private LoginRepository loginRepository;

    // Authenticate user safely
    public boolean authenticate(String username, String password) {
        return loginRepository.findFirstByUsername(username)
                .map(user -> user.getPassword().equals(password))
                .orElse(false);
    }

    // Optional: get Login object if needed
    public Login getUserByUsername(String username) {
        return loginRepository.findFirstByUsername(username).orElse(null);
    }
}
