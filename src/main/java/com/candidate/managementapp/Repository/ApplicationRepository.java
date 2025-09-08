package com.candidate.managementapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.candidate.managementapp.model.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,Integer> {

}
