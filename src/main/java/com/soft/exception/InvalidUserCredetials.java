package com.soft.exception;

public class InvalidUserCredetials extends RuntimeException{
	public InvalidUserCredetials(String message) {
		super(message);
	}

}
