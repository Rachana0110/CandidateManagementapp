package com.candidate.managementapp.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.candidate.managementapp.model.Register;

@Repository
public interface RegisterRepository extends JpaRepository<Register, Integer> {

    // Return first user matching username (if exists)
    Optional<Register> findFirstByUsername(String username);

    // Return first user matching email (if exists)
    Optional<Register> findFirstByEmail(String email);

    // If you ever want all duplicates
    List<Register> findAllByEmail(String email);
    List<Register> findAllByUsername(String username);
}
