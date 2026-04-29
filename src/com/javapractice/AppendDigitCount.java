package com.javapractice;

public class AppendDigitCount {

	public static void main(String[] args) {
		
		int arr[]= {1,12,133,15,2};
		
		for (int i=0; i<arr.length;i++) {
			
			int num = arr[i];
			int temp = num;
			int count = 0;
			
			//count digits
			while (temp > 0) {
				temp = temp / 10;
				count++;
				
			}
			
			//Append digit count
			arr[i] = num * 10 + count;
			
			System.out.print(arr[i] + " ");
		}

	}

}
