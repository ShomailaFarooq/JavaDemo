package com.hsbc.day4.assignment6;

//InvalidRangeException class created
public class InvalidRangeException extends Exception{

	public InvalidRangeException() {
		super();
		
	}

	public InvalidRangeException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	
	}

	public InvalidRangeException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public InvalidRangeException(String message) {
		super(message);
		
	}

	public InvalidRangeException(Throwable cause) {
		super(cause);
		
	}

}
