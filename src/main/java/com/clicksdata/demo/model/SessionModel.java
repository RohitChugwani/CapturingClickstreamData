package com.clicksdata.demo.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;



@Entity
@Table(name = "sessions")
public class SessionModel {
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB primary key
	    private Long id;

	    @Column(name = "session_id", unique = true, nullable = false)
	    private String sessionId;

	    @Column(name = "user_id", nullable = false)
	    private Long userId;

	    @Column(name = "start_time", nullable = false)
	    private LocalDateTime startTime;

	    @Column(name = "end_time")
	    private LocalDateTime endTime;

	    // Constructors, getters, setters
	    public SessionModel() {}

	    public SessionModel(Long userId) {
	        this.sessionId = UUID.randomUUID().toString();
	        this.userId = userId;
	        this.startTime = LocalDateTime.now();
	    }

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getSessionId() {
			return sessionId;
		}

		public void setSessionId(String sessionId) {
			this.sessionId = sessionId;
		}

		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
		}

		public LocalDateTime getStartTime() {
			return startTime;
		}

		public void setStartTime(LocalDateTime startTime) {
			this.startTime = startTime;
		}

		public LocalDateTime getEndTime() {
			return endTime;
		}

		public void setEndTime(LocalDateTime endTime) {
			this.endTime = endTime;
		}

	    // Getters & setters...
	    
	}



