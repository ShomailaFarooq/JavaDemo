package com.hsbc.day4.assignment3;

//This program shows the usage of throw keyword
public class ThrowClass {
	static void ThrowFunction() {
		try {
			throw new NullPointerException("Null Pointer Exception");
		} catch (NullPointerException e) {
			System.out.println("Caught inside throw function");
		}
	}

	public static void main(String args[]) {
		try // the ThrowFunction is called within the try block
		{
			ThrowFunction();
		} catch (NullPointerException e) {
			System.out.println("Exception Caught");
		}
	}
}
