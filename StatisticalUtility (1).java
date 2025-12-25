package com.hsbc.day4.assignment6;

public class StatisticalUtility {

	// to calculate the average value of given data
	public int getAverageValue(int data[], int min, int max) throws InvalidRangeException {
		int s = 0;
		int avg;
		int ans = 0;
		for (int i = 0; i < data.length; i++) {
			s += data[i];
		}
		avg = s / data.length;
		if (avg >= min && avg <= max) {
			return avg;
		}
		throw new InvalidRangeException(); // throws an invalid range exception when value of average is out of range
	}

}
