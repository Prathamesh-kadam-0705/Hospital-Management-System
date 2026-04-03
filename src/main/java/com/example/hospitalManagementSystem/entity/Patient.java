package com.example.hospitalManagementSystem.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKey;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient {

	@Id
	private Long id;
	
	private String fullName;
	
	private String email;
	
	private String address;
	
	private LocalDate birthDate;
	
	private String gender;
	
	@OneToOne
	@MapsId
	@JoinColumn(name = "id")
	private User user;
	
	private String photoUrl;
	
	private String coverPhotoUrl;
	
	@OneToOne(mappedBy = "patient")
	private Doctor doctor;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
}
