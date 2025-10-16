package com.social.userservice.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	private String secret = "mySecret";
	private long expiration = 86400000;
	
	@SuppressWarnings("deprecation")
	public String generateToken(String username) {
		return Jwts.builder().setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+expiration))
				.signWith(SignatureAlgorithm.HS512,secret)
				.compact();
	}
	
	public Claims getClaims(String token) {
		return Jwts.parser().setSigningKey(secret).build().parseClaimsJws(token).getPayload();
	}
	
	public boolean isValid(String token, String username) {
		final String tokenUsername = getClaims(token).getSubject();
		return (tokenUsername.equals(username) && !getClaims(token).getExpiration().before(new Date()));
	}
}
