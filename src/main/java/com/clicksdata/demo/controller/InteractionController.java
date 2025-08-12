package com.clicksdata.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clicksdata.demo.dto.InteractionDto;
import com.clicksdata.demo.model.UserInteraction;
import com.clicksdata.demo.service.IInteractionService;

@RestController
@RequestMapping("/interaction")
@CrossOrigin(origins = "*")
public class InteractionController {
	
	@Autowired
	IInteractionService interactionService ;
	
	 @PostMapping("/record")
	 public UserInteraction recordInteraction(@RequestBody InteractionDto request) {
	        return interactionService.saveInteraction(request);
	    }

}
