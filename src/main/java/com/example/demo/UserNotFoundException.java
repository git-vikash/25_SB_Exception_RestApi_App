package com.example.demo;


public class UserNotFoundException extends RuntimeException  {

	public UserNotFoundException(String msg) {
		super(msg);
	}
}
