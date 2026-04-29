package com.javapractice;

public class RearrangeArray {

	public static void main(String[] args) {
		
		int arr[] = {1,2,-1,3,-9,7,-3,6,-5,-9,1,2,9};
		
		int firstPos = 0;
		int firstNeg = 0;
		int posIndex = -1;
		int negIndex = -1;
		
		
		for (int i=0; i<arr.length; i++) {
			if(arr[i] > 0 && posIndex == -1) {
				firstPos = arr[i];
				posIndex = i;
				
			}
			if(arr[i] < 0 && negIndex == -1) {
				firstNeg = arr[i];
				negIndex = i;
				
				}
		}
		
		System.out.print( firstPos + " " + firstNeg + " " );
		
		for(int i=0; i<arr.length; i++) {
			if(i != posIndex && i != negIndex) {
				
			}
		}
		
		System.out.println(arr + " ");
	
	}

}
