package com.javapractice;

import java.util.Scanner;

public class StringHandling {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Festival");
		String input = sc.nextLine();
		
		int count = 0;
		String vowels = "";
		String consonants = "";
		
		for (int i=0 ; i<input.length(); i++) {
			char ch = input.charAt(i);
			
			if(Character.isLetter(ch)) {
				count++;
				
				char lower = Character.toLowerCase(ch);
				
				if( lower == 'a' || lower == 'e' || lower =='i' || lower =='o' || lower == 'u' ) {
					vowels += lower;
					
					
					
				}else {
					consonants += Character.toUpperCase(ch);
					
					
					
				}
			}
		}

		
	
		System.out.println("words count:" + count);
		System.out.println("vowels:" + vowels);
		System.out.println("constants:" + consonants);
	}

}
