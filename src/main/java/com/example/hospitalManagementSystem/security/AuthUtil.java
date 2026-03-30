package com.example.hospitalManagementSystem.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.example.hospitalManagementSystem.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthUtil {

	@Value("${jwt.secretKey}")
	private String secretKey;
	
	private SecretKey getSecretKey() {
		return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
	}
	
	public String generateSecreteKey(User user) {
		
		return  Jwts.builder()
			.subject(user.getUsername())
			.claim("userId", user.getId().toString())
			.issuedAt(new Date())
			.expiration(new Date(System.currentTimeMillis()+ 1000*60*10))
			.signWith(getSecretKey())
			.compact();
	}
	
	public String getUsernameFromToken(String token) {
		Claims claims = Jwts.parser()
			.verifyWith(getSecretKey())
			.build()
			.parseSignedClaims(token)
			.getPayload();
		
		return claims.getSubject();
	}
}
