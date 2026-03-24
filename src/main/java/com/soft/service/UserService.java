package com.soft.service;

import com.soft.model.UserModel;

public interface UserService {
	
	public UserModel saveUserService(UserModel userModel);
	public UserModel getUserById(int id);
	public UserModel userLoginService(String email, String password);

}
