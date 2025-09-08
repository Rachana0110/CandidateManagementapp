package com.candidate.managementapp.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	private String fullName;
	private String email;
	private String contact;
	private String address;
	private LocalDate date;
	private String skills;
	private int experience;
	private String url;
	public Object getUsername() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setUsername(String loggedInUser) {
		// TODO Auto-generated method stub
		
	}
	
	

}
