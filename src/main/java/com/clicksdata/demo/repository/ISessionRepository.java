package com.clicksdata.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clicksdata.demo.model.SessionModel;

@Repository
public interface ISessionRepository extends JpaRepository<SessionModel,Long> {
	 SessionModel findBySessionId(String sessionId);

}
