package com.clicksdata.demo.dto;

public class InteractionDto {
	public Long userId;
    public String sessionId;
    public String action;
    public Integer durationSeconds;
	public InteractionDto(Long userId, String sessionId, String action,
			Integer durationSeconds) {
		super();
		this.userId = userId;
		this.sessionId = sessionId;
		this.action=action;
		this.durationSeconds = durationSeconds;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	
	public Integer getDurationSeconds() {
		return durationSeconds;
	}
	public void setDurationSeconds(Integer durationSeconds) {
		this.durationSeconds = durationSeconds;
	}
    
    

}
