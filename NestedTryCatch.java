package com.hsbc.day4.assignment3;

//This program shows nested try catch
public class NestedTryCatch {

	public static void main(String[] args) {
		try {
			// try block1
			try { // this try block is within another try block
				System.out.println("Try Block1");
				int num = 15 / 0;
				System.out.println(num);
			} catch (ArithmeticException e1) {
				System.out.println("Block1 Exception: e1");
			}
			// try block2
			try {
				System.out.println("Try Block2");
				int num = 100 / 0;
				System.out.println(num);
			} catch (ArrayIndexOutOfBoundsException e2) {
				System.out.println("Block2 Exception: e2");
			}
		} // catch block of outer try block
		catch (ArithmeticException e3) {
			System.out.println("Main Block Arithmetic Exception");
		}
	}
}
