package com.soft.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.soft.exception.InvalidUserCredetials;
import com.soft.model.UserModel;
import com.soft.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/saveUser")
	public ResponseEntity<UserModel> saveUser(@RequestBody UserModel userModel){
		UserModel savedUserResp = userService.saveUserService(userModel);
		if(savedUserResp != null) {
			return ResponseEntity.status(HttpStatus.CREATED).body(savedUserResp);
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		
	}
	
	@GetMapping("/userById")
	public ResponseEntity<Object> getUserById(@RequestParam int id){
		UserModel userByIdResp = userService.getUserById(id);
		if(userByIdResp != null) {
			return ResponseEntity.status(HttpStatus.OK).body(userByIdResp);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with Id "+id);
					
		}
	}
	
	@GetMapping("/login")
	public ResponseEntity<Object> userLogin(@RequestParam String email, @RequestParam String password){
		
		UserModel loggedUserResp = userService.userLoginService(email, password);
		if(loggedUserResp != null) {
			return ResponseEntity.status(HttpStatus.OK).body(loggedUserResp);
		}else {
			throw new InvalidUserCredetials("Please check your email and password for login");
					
		}
	
}
	

}
