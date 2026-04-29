package com.javapractice;

import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("-------------welcome--to------payment----------");
		System.out.println("Enter the Transaction Id : ");
		String trnsId=sc.next();
		System.out.println("Enter the Amount : ");
		double ammount=sc.nextDouble();
		
		System.out.println("---------------------------------");
		System.out.println("----Payment--Options-----");
		System.out.println("1.CreditCardPayment");
		System.out.println("2.DebitCardPayment");
		System.out.println("3.UPIPayment");
		
		System.out.println("Enter the option : ");
		int option=sc.nextInt();
		
		switch(option) {
		
		case 1:
			Payment p1 = new CreditCardPayment("TXN1001", 5000);
			p1.processPayment();
			break;
		case 2:
			Payment p2 = new DebitCardPayment("TXN1002", 3000);
			p2.processPayment();
			break;
		case 3:
			Payment p3 = new UPIPayment("TXN1003", 1500);
			p3.processPayment();
			break;
			
		}
		
		
		
		System.out.println("---------------------------");
		
		System.out.println("---------------------------");
		
		
	}

}
