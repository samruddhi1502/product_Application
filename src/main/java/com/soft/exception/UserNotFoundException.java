package com.soft.exception;

public class UserNotFoundException extends RuntimeException{
	
	public UserNotFoundException(String Message) {
		super(Message);
		System.out.println("User not found");
	}

}
