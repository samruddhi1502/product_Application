package com.soft.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.soft.exception.InvalidUserCredetials;
import com.soft.exception.UserNotFoundException;
import com.soft.model.UserModel;
import com.soft.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserModel saveUserService(UserModel userModel) {
		
		UserModel savedUser = userRepository.save(userModel);
		return savedUser;
	}

	@Override
	public UserModel getUserById(int id) {
		Optional<UserModel> getUserById = userRepository.findById(id);
		UserModel existingUser = null;
		if(getUserById.isPresent()) {
			existingUser = getUserById.get();
			return existingUser;
		}else {
			throw new UserNotFoundException("User not exist in DB with id "+id);
		}
		
	}

	@Override
	public UserModel userLoginService(String email, String password) {
		UserModel loggedUser = userRepository.userLoginRespo(email, password);
		return loggedUser;
	}

}
