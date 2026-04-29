package com.javapractice;

public class Pattern {

	public static void main(String[] args) {
		int[] arr= {13,2,8,4,5,1};
		int n=arr.length;
        int maxfromright=arr[n-1];
       System.out.println(maxfromright+"");
        
		for (int i=arr.length-2;i>=0;i--) {
	
			if(arr[i]>maxfromright) {
				
				maxfromright=arr[i];
				
				System.out.println(maxfromright+"");
				
			}
		}
		
	}

}
