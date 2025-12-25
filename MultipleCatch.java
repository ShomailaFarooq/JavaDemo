package com.hsbc.day4.assignment3;

//this program shows the concept of multiple catch
public class MultipleCatch {
	public static void main(String[] args) {
		// try block containing exception prone code
		try {
			System.out.println("try Block"); // try block contains the code which might throw exception
			int size = 10 / 0;
		}
		// multiple catch blocks
		catch (ArithmeticException e) // catch block prints the given statement and no exception is thrown as output
		{
			System.out.println("Arithmetic Exception :: Divide by zero!!");
		} catch (Exception e) {
			System.out.println("Exception :: " + e.getMessage());
		}
	}

}
