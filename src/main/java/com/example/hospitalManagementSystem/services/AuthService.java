package com.example.hospitalManagementSystem.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.hospitalManagementSystem.DTO.LoginRequest;
import com.example.hospitalManagementSystem.DTO.LoginResponce;
import com.example.hospitalManagementSystem.DTO.SignupRequest;
import com.example.hospitalManagementSystem.DTO.SignupResponce;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.entity.User;
import com.example.hospitalManagementSystem.repository.PatientRepository;
import com.example.hospitalManagementSystem.repository.UserRepository;
import com.example.hospitalManagementSystem.security.AuthUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository userRepository;
	private final PatientRepository patientRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthUtil authUtil;
	private final AuthenticationManager authenticationManager;
	
	public SignupResponce signup(SignupRequest signupRequest) {
		
		if(userRepository.findByUsername(signupRequest.getUsername()).isPresent()) {
			throw new RuntimeException("User already present");
		}
		
		 User user = userRepository.save(User.builder()
		            .username(signupRequest.getUsername())
		            .password(passwordEncoder.encode(signupRequest.getPassword()))
		            .role("ROLE_PATIENT")
		            .build()
		    );
		
		 Patient patient = new Patient();
		    patient.setUser(user); 
		    patient.setId(user.getId());
//		    patient.setEmail(user.getUsername()); 

		    patientRepository.save(patient);
		
		return new SignupResponce(user.getUsername(),"User Create Successfully");
		
	}
	
	public LoginResponce login(LoginRequest loginRequest) {
		
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
				);
		
		User user = (User) authentication.getPrincipal();
		
		String jwt = authUtil.generateSecreteKey(user);
		
		return new LoginResponce(user.getUsername(),jwt);
	}
	
}
