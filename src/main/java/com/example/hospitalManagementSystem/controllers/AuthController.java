package com.example.hospitalManagementSystem.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hospitalManagementSystem.DTO.LoginRequest;
import com.example.hospitalManagementSystem.DTO.LoginResponce;
import com.example.hospitalManagementSystem.DTO.SignupRequest;
import com.example.hospitalManagementSystem.DTO.SignupResponce;
import com.example.hospitalManagementSystem.services.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/user")
public class AuthController {
	
	private final AuthService authService;
	
	@PostMapping("/signup")
	public ResponseEntity<SignupResponce> signup(@RequestBody SignupRequest signupRequest){
		
		SignupResponce signupResponce = authService.signup(signupRequest);
		
		return ResponseEntity.ok(signupResponce);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponce> login(@RequestBody LoginRequest loginRequest){
		
		LoginResponce loginResponce = authService.login(loginRequest);
		
		return ResponseEntity.ok(loginResponce);
	}
	

}
