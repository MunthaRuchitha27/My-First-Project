package com.javapractice;

public class MinimumJumps {

	public static void main(String[] args) {
		int arr[] = {1,3,2,1,1,6};
		
		int jumps = 0;
		int currentEnd = 0;
		int farest = 0;
		for (int i=0; i< arr.length-1; i++) {
			
			//find the farest we can reach
			
			farest = Math.max(farest,i + arr[i]);
			
			//if we reach current end,increase jumps
			if(i == currentEnd) {
				jumps++;
				currentEnd = farest; 
				
			}
		}

		System.out.println("Minimum jumps needed: " + jumps);
		
	}

}

