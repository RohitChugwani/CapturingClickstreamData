package com.clicksdata.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clicksdata.demo.model.UserModel;

@Repository
public interface UserRepo extends JpaRepository<UserModel,Long>{
	UserModel findByEmail(String email);

}
