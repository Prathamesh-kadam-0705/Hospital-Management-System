package com.example.hospitalManagementSystem.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.hospitalManagementSystem.DTO.PatientInfoResponce;
import com.example.hospitalManagementSystem.DTO.SetPatientRequest;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.repository.PatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {

	private final PatientRepository patientRepository;
	
	public List<PatientInfoResponce> getAllPatient(){
		
		List<Patient> patients = patientRepository.findAll();
		
		return patients.stream().map(
				patient ->createPatientInfoResponce(patient)
					).toList();
	}
	
	public PatientInfoResponce getPatient(Long id) {
		
		Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
		
		return createPatientInfoResponce(patient);
	}
	
	@Transactional
	public PatientInfoResponce setPatient(Long id,SetPatientRequest setPatientRequest) {
		
		Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found with id:"+id));
		
		if(setPatientRequest.getUsername() != null) {
			patient.getUser().setUsername(setPatientRequest.getUsername());
		}
		
		if(setPatientRequest.getGender() != null) {
			patient.setGender(setPatientRequest.getGender());;
		}
		
		if(setPatientRequest.getEmail() != null) {
			patient.setEmail(setPatientRequest.getEmail());
		}
		
		if(setPatientRequest.getAddress() != null) {
			patient.setAddress(setPatientRequest.getAddress());
		}
		
		if(setPatientRequest.getBirthDate() != null) {
		    patient.setBirthDate(setPatientRequest.getBirthDate());
		}
		
		if(setPatientRequest.getPhotoUrl() != null) {
			patient.setPhotoUrl(setPatientRequest.getPhotoUrl());
		}
		
		if(setPatientRequest.getFullName() != null) {
			patient.setFullName(setPatientRequest.getFullName());
		}
		
		
		if(setPatientRequest.getCoverPhotoUrl() != null) {
			patient.setCoverPhotoUrl(setPatientRequest.getCoverPhotoUrl());
		}
		
		patientRepository.save(patient);
		
		return createPatientInfoResponce(patient);
	}
	
	private PatientInfoResponce createPatientInfoResponce(Patient patient) {
		 return new PatientInfoResponce(
					patient.getId(), 
					patient.getUser().getUsername(), 
					patient.getFullName(),
					patient.getGender(),
					patient.getEmail(), 
					patient.getAddress(), 
					patient.getBirthDate(),
					patient.getPhotoUrl(),
					patient.getCoverPhotoUrl()
				);
	}
}
