package com.clicksdata.demo.service;

import org.springframework.http.ResponseEntity;

import com.clicksdata.demo.Response;
import com.clicksdata.demo.dto.LoginDto;
import com.clicksdata.demo.dto.UserDto;

public interface IUserService {
	public ResponseEntity<String> add(UserDto user);

	public ResponseEntity<Response> login(LoginDto logindto);

	public void logoutSession(String sessionId);

}
