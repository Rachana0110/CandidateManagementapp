package com.candidate.managementapp.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.candidate.managementapp.model.Login;

@Repository
public interface LoginRepository extends JpaRepository<Login, Integer> {

    // Return first matching username if exists
    Optional<Login> findFirstByUsername(String username);
}
