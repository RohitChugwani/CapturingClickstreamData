package com.clicksdata.demo;

public class Response {
	    private String message;
	   
	    private Long userId;
	    private String sessionId;

	    public Response(String message,Long userId,String sessionId) {
	        this.message = message;
	        this.sessionId = sessionId;
	        this.userId=userId;
	    }


		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public String getSessionId() {
			return sessionId;
		}

		public void setSessionId(String sessionId) {
			this.sessionId = sessionId;
		}
	    

	    // Getters & setters...
	}



