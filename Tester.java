package com.hsbc.day4.assignment6;
import java.util.Scanner;

public class Tester {
	public static void main(String[] args) {
		int[] data = new int[5];
		DataCollector dc = new DataCollector();
		System.out.println("Enter numbers: ");
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<5;i++) {
			int num = sc.nextInt();
			data[i] = num;
		}
		
		try {
			System.out.println(dc.getAverageValue(data, 1, 2));
		} catch (InvalidRangeException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


}
