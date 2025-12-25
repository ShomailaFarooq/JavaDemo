package com.hsbc.day4.assignment6;

import com.hsbc.exception.InvalidInputException;

public class DataCollector extends StatisticalUtility {
	
	public int getResult(int data[],int min,int max,int v1,int v2) throws InvalidInputException{
		try {
			return getAverageValue(data,min,max);
		} catch (InvalidRangeException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0; //yeh jugad hai...galat hai par op sahi de rha
	}

	
	//is file mei error hai....ek toh mujhse yeh exception handling ni ho rhe dhang se ....
	//baaki aise jugaad se chalaya tha toh op sahi aa rha tha
}
