package com.clicksdata.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clicksdata.demo.model.UserInteraction;

@Repository
public interface IUserInteraction extends JpaRepository<UserInteraction, Long>{

}
