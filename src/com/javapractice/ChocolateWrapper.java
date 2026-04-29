package com.javapractice;

public class ChocolateWrapper {

	public static void main(String[] args) {
		
		int money = 25;
		int price = 5;
		
		int chocolates = money/price;
		
		int wrappers = chocolates;
		int total = chocolates;
		
		while (wrappers >=3) {
			
			int freechocolates = wrappers/3;
			
			total = total + freechocolates;
			wrappers =(wrappers % 3) + freechocolates;
		}
		
		System.out.println("Total chocolats eaten: " + total);
	}

}
