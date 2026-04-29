package com.javapractice;

public class RoundFigure {

	public static void main(String[] args) {
		int arr[] = {92,86,99,18,36,41};
		
		
		for (int i=0; i<arr.length; i++) {
		
		int lastDigit = arr[i] % 10;
		
		if(lastDigit >=5) {
			arr[i] = arr[i] + (10 -lastDigit);
			
		}else {
			arr[i] = arr[i] -lastDigit;
			
		}
		
			System.out.print(arr[i] + " ");
		}
		
	}

}
