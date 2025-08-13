package com.clicksdata.demo.service;

import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.clicksdata.demo.repository.ISessionRepository;
import com.clicksdata.demo.repository.UserRepo;
import com.clicksdata.demo.Response;
import com.clicksdata.demo.dto.LoginDto;
import com.clicksdata.demo.dto.UserDto;
import com.clicksdata.demo.model.SessionModel;
import com.clicksdata.demo.model.UserModel;
import com.clicksdata.demo.utils.JwtUtility;

@Service
public class UserService implements IUserService {
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	ISessionRepository sessionRepo;
	
	@Autowired
	JwtUtility jwt;

	@Override
	public ResponseEntity<String> add(UserDto user) {
		// TODO Auto-generated method stub
		UserModel new_user = modelMapper.map(user,UserModel.class);
		new_user.setPassword(passwordEncoder.encode(user.getPassword()));
		userRepo.save(new_user);
		
		return new ResponseEntity("User added successfully",HttpStatus.OK);
	}

	@Override
	public ResponseEntity<Response> login(LoginDto logindto) {
		UserModel user = userRepo.findByEmail(logindto.getEmail());
		if(user==null)
		        throw new RuntimeException("User not found");

		if (!passwordEncoder.matches(logindto.getPassword(), user.getPassword())) {
		        throw new RuntimeException("Invalid password");
		    }

		    // ✅ Create a new session
		    SessionModel session = new SessionModel(user.getUserId());
		    sessionRepo.save(session);

		    // ✅ Return sessionId to frontend
		    Response response = new Response("Login successful",user.getUserId(), session.getSessionId());
		
		return new ResponseEntity(response,HttpStatus.OK);
	}

	@Override
	public void logoutSession(String sessionId) {
		// TODO Auto-generated method stub
		    System.out.println(sessionId);
	        SessionModel session = sessionRepo.findBySessionId(sessionId);

	        // Set end time
	        session.setEndTime(LocalDateTime.now());

	        sessionRepo.save(session);  // update session in DB
	    
	}

}
