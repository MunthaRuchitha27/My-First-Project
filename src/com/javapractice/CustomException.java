package com.javapractice;

public class CustomException {
	
	class InvalidAgeException extends Exception {
	    InvalidAgeException(String msg) {
	        super(msg);
	    }
	}
}
