package com.clicksdata.demo.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

	@Entity
	@Table(name = "user_interactions")
	public class UserInteraction {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    // Link to the user table (assuming 'users' table exists)
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "user_id", nullable = false)
	    private UserModel user;

	    // Link to session table
	    @Column(name = "session_id", nullable = false)
	    private String sessionId;

	    // Type of event: VIDEO_START, VIDEO_PAUSE, QUIZ_ATTEMPT, etc.
	    @Column(name = "action",nullable = false ,length = 50)
	    private String action;


	    // Exact time when the event happened
	    @Column(name = "timestamp", nullable = false)
	    private LocalDateTime timestamp;

	    // Optional: duration in seconds for events like video play
	    @Column(name = "duration_seconds")
	    private Integer durationSeconds;

	    public UserInteraction() {}

	    public UserInteraction(UserModel user, String sessionId, String action, LocalDateTime timestamp, Integer durationSeconds) {
	        this.user = user;
	        this.sessionId = sessionId;
	        this.action = action;
	        this.timestamp = timestamp;
	        this.durationSeconds = durationSeconds;
	    }

	    // Getters and Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public UserModel getUser() { return user; }
	    public void setUser(UserModel user) { this.user = user; }

	    public String getSessionId() { return sessionId; }
	    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

	   
	    public String getAction() {
			return action;
		}

		public void setAction(String action) {
			this.action = action;
		}

		public LocalDateTime getTimestamp() { return timestamp; }
	    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

	    public Integer getDurationSeconds() { return durationSeconds; }
	    public void setDurationSeconds(Integer durationSeconds) { this.durationSeconds = durationSeconds; }
	}


