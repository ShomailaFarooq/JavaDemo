package com.hsbc.day4.assignment6;

import java.util.Scanner;

public class Tester {
	public static void main(String[] args) {
		int[] data = new int[5]; // input taken from user
		DataCollector dc = new DataCollector(); // DataCollector object created
		System.out.println("Enter numbers: ");
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < 5; i++) {
			int num = sc.nextInt();
			data[i] = num;
		}

		try {
			System.out.println(dc.getResult(data, 1, 20)); // prints the average value of data
		} catch (InvalidInputException e) {
			System.out.println("Invalid Input");
		}
	}

}
