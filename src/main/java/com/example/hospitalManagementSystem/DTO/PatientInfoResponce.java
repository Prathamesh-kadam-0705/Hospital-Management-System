package com.example.hospitalManagementSystem.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Setter;

@Data
@Setter
@AllArgsConstructor
public class PatientInfoResponce {

	private Long id;
	
	private String fullName;
	
	private String username;
	
	private String gender;
	
	private String email;
	
	private String address;
	
	private LocalDate birthDate;
	
	private String photo;
	
	private String coverPhoto;
}
