package com.clicksdata.demo.utils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.clicksdata.demo.dto.LoginDto;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

	@Component
	public class JwtUtility implements Serializable {


		private static final long serialVersionUID = 2179508099775547989L;

		LoginDto userDto = new LoginDto();

		// @Value("${jwt.secret}")
		private String secret = "qwerty123";

		public String generateToken(LoginDto loginDto) {
			Map<String, Object> claims = new HashMap<>();
			claims.put("Email", loginDto.getEmail());
			claims.put("Password", loginDto.getPassword());

			System.out.println("Claims:" + claims);
			System.out.println("Generated Token for :" + loginDto.getEmail());
			System.out.println("Generated Token for :" + loginDto.getPassword());

			return doGenerateToken(claims);

		}

		private String doGenerateToken(Map<String, Object> claims) {
			return Jwts.builder().setClaims(claims)
					.signWith(SignatureAlgorithm.HS512, secret).compact();
		}

		public LoginDto decode(String token) {
			final Map<String, Object> claims = Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
			userDto.setEmail((String) claims.get("Email"));
			userDto.setPassword((String) claims.get("Password"));
			return userDto;
		}

	}

