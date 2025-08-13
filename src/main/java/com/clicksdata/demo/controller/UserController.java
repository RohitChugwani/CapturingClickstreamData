package com.clicksdata.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clicksdata.demo.Response;
import com.clicksdata.demo.dto.LoginDto;
import com.clicksdata.demo.dto.UserDto;
import com.clicksdata.demo.model.UserModel;
import com.clicksdata.demo.service.IUserService;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {
	
	@Autowired
	IUserService userService;
	
	@GetMapping("/hello")
	public String printHello() {
		return "Hello";
	}
  
	@PostMapping("/add")
	public ResponseEntity<String> AddUser(@RequestBody UserDto user) {
		ResponseEntity response =userService.add(user);
		return response;
		
		}
	
	@PostMapping("/login")
	public ResponseEntity<Response> login(@RequestBody LoginDto logindto){
		ResponseEntity response = userService.login(logindto);
		return response;
}
	 @PostMapping("/logout")
	 public ResponseEntity<String> logout(@RequestBody String sessionId) {
	       // String sessionId = body.get("sessionId");
//	        if (sessionId == null) {
//	            return ResponseEntity.badRequest().body("Session ID is required");
//	        }

	        userService.logoutSession(sessionId);
	        return ResponseEntity.ok("Logout successful");
	    }
}
