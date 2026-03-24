package com.soft.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.soft.model.UserModel;

public interface UserRepository extends CrudRepository<UserModel, Integer>{
	@Query("FROM UserModel where email=:email AND password=:password")
	public UserModel userLoginRespo(String email, String password);

}
