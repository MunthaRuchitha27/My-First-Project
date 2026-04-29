package com.javapractice;

import java.util.Scanner;
public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num=sc.nextInt();
		
		int original = num;
		int sum=0;
		int digits =0;
		  //count number of digits
		int temp =num;
		while (temp !=0) {
			digits++;
			temp =temp/10;
			
		}
		
		//step 2:calculate sum of digits^digits
		temp=num;
		while (temp !=0) {
			int digit = temp % 10;
			sum +=(int) Math.pow(digit, digits);
			temp=temp/10;
			
		}
		
		//step 3: compare
		if (sum == original)
			System.out.println("Armstrong Number");
		else
			System.out.println("Not an armstrong Number");

	}

}
