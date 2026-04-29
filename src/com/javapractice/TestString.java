package com.javapractice;

import java.util.Scanner;

public class TestString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String str =sc.nextLine();
		
		int [] arr =new int[127];
		
		for (int i=0 ; i<str.length(); i++) {
			arr[str.charAt(i)] ++;
			
			}
		
		for(int i=0 ; i<127 ; i++) {
			if(arr[i]>0) {
				System.out.println((char) i +":" + arr[i]);
			}
		}

		
	}

}
