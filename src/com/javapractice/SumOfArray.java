package com.javapractice;

public class SumOfArray {

	public static void main(String[] args) {
		
		int arr[] = {12,132,1,34,57};
		int result[] = new int[arr.length];
		
		for (int i=0; i<arr.length; i++) {
			
			int original = arr[i];
			int temp = original;
			int sum = 0;
			
			while(temp > 0) {
				
				sum = sum + temp % 10;
				temp = temp / 10;
				
				
			}
			
			result [i] = Integer.parseInt(original + "" + sum);
			
		}
	
	for(int i=0; i<result.length; i++) {
		System.out.print(result [i] + " ");
		
		}
	
     }

}
