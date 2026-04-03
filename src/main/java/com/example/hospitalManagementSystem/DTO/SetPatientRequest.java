package com.example.hospitalManagementSystem.DTO;

import java.time.LocalDate;

import lombok.Data;

@Data
public class SetPatientRequest {

	private String username;
	
	private String fullName;
	
	private String gender;
	
	private String email;
	
	private String address;
	
	private LocalDate birthDate;
	
	private String photoUrl;
	
	private String coverPhotoUrl;
}
