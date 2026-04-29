package com.javapractice;

public class AppendDigitSum {

	public static void main(String[] args) {
		
		int arr[] = {23,7,456,89};
		
		for (int i=0; i<arr.length; i++) {
			
			int num = arr[i];
			int temp = num;
			int sum = 0;
			
			//find digit sum
			while (temp > 0) {
				sum = sum + temp % 10;
				temp = temp/10;
				
			}
			
			
			
		}

	}

}
