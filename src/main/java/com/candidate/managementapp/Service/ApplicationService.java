package com.candidate.managementapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.candidate.managementapp.Repository.ApplicationRepository;
import com.candidate.managementapp.model.Application;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository appRepository;

    // Save or update application
    public Application saveApplication(Application application) {
        return appRepository.save(application);
    }

    // Get all applications
    public List<Application> getAllApplications() {
        return appRepository.findAll();
    }

    // Get application by ID
    public Optional<Application> getApplicationById(int id) {
        return appRepository.findById(id);
    }

    // Delete application by ID
    public void deleteApplicationById(int id) {
        appRepository.deleteById(id);
    }
}
