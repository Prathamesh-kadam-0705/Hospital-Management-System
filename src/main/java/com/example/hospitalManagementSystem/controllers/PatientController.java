package com.example.hospitalManagementSystem.controllers;

import java.util.List;

import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hospitalManagementSystem.DTO.PatientInfoResponce;
import com.example.hospitalManagementSystem.DTO.SetPatientRequest;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.services.PatientService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/patient/info")
public class PatientController {

	private final PatientService patientService;
	
	@GetMapping("/{id}")
	public ResponseEntity<PatientInfoResponce> getPatient(@PathVariable Long id){
		
		PatientInfoResponce patientInfoResponce = patientService.getPatient(id);
		return ResponseEntity.ok(patientInfoResponce);
	}
	
	@GetMapping
	public ResponseEntity<List<PatientInfoResponce>> getAllPatients(){
		
		List<PatientInfoResponce> patients = patientService.getAllPatient();
		
		return ResponseEntity.ok(patients);
	}
	
	@PatchMapping("/setInfo/{id}")
	public ResponseEntity<PatientInfoResponce> setPatient(@PathVariable Long id,@RequestBody SetPatientRequest setPatientRequest){
		
		PatientInfoResponce patientInfoResponce = patientService.setPatient(id, setPatientRequest);
		
		return ResponseEntity.ok(patientInfoResponce);
	}
}
