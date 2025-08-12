package com.clicksdata.demo.service;

import com.clicksdata.demo.dto.InteractionDto;
import com.clicksdata.demo.model.UserInteraction;

public interface IInteractionService {

	UserInteraction saveInteraction(InteractionDto request);

}
