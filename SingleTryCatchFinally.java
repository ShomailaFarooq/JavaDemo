package com.hsbc.day4.assignment3;

//This program shows single try catch finally
public class SingleTryCatchFinally {
	public static void main(String[] args) {
		try { // try block contains code which might throw exception
			System.out.println("Try Block");
			int data = 150 / 5;
			System.out.println(data);
		}
		// catch block
		catch (Exception e) {
			System.out.println("Catch Block");
			System.out.println(e);
		}
		// finally block
		finally {
			System.out.println("Finally Block");
			System.out.println("No Exception!!finally block executed");
		}
	}
}
