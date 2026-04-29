package com.javapractice;

public class PascalTriangle {

	public static void main(String[] args) {
		
	int n = 5;
	 for (int i=0; i<n; i++) {
		 
		 //spaces
		 for (int s=1; s<=n-i; s++) {
			 System.out.print(" ");
			 
		 }
		 
		 int num=1;
		 
		 for (int j=0; j<=i; j++) {
			 System.out.print(num + " ");
			 
			 
			 //formula
			 num=num*(i-j)/(j+1);
			 
		 }
		 System.out.println();
	 }

	}

}
