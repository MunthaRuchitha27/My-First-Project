package com.javapractice;

public class Dignols {

	public static void main(String[] args) {
		
		int [][] a= {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		
		int n=a.length;
		
		for (int i=0; i<n; i++) {
			
			if (i%2==0) {
				for (int j=0; j<n/2; j++) {
					int temp= a[i][j];
					a[i][j]=a[i][n-1-j];
					a[i][n-1-j]=temp;
					
				}
			} else {
				for (int j=0; j<n; j++) {
					a[i][j]=a[i][j]*2;
					
				}
			}
		}
		
		for (int i=0; i<n; i++) {
			a[i][i]=a[i][i] * a[i][i];
		}
		
		System.out.print("output");
		for (int i=0; i<n; i++) {
			for (int j=0; j<n; j++);
			System.out.println(a[i][i] +" ");
		}
		System.out.println();
	
		
	}

}
