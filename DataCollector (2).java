package com.hsbc.day4.assignment6;

//DataCollector class which extends the StatisticalUtility class
public class DataCollector extends StatisticalUtility {

	public int getResult(int data[], int min, int max) throws InvalidInputException {

		try {
			return getAverageValue(data, min, max);
		} catch (InvalidRangeException e) {
			throw new InvalidInputException();
		}
	}
}
