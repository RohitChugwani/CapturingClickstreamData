package com.clicksdata.demo.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clicksdata.demo.dto.InteractionDto;
import com.clicksdata.demo.model.UserInteraction;
import com.clicksdata.demo.model.UserModel;
import com.clicksdata.demo.repository.IUserInteraction;
import com.clicksdata.demo.repository.UserRepo;

@Service
public class InteractionService implements IInteractionService {
	@Autowired
    private IUserInteraction interactionRepository;

    @Autowired
    private UserRepo userRepository;


	@Override
	public UserInteraction saveInteraction(InteractionDto request) {
		
	        UserModel user = userRepository.findById(request.userId)
	                .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.userId));

	        UserInteraction interaction = new UserInteraction(
	                user,
	                request.getSessionId(),
	                request.action,
	                LocalDateTime.now(), // current timestamp
	                request.durationSeconds
	        );

	        return interactionRepository.save(interaction);
	    
	}

}
