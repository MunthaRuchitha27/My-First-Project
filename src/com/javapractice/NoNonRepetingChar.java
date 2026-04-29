package com.javapractice;

public class NoNonRepetingChar {

	public static void main(String[] args) {
		String  input = "aabbcc";
		boolean found = false;
		
		for(int i=0; i<input.length(); i++) {
			char ch = input.charAt(i);
			int count = 0;
			
			
			for(int j=0; j<input.length(); j++) {
				if(ch== input.charAt(j)) {
				count++;
				
			}
		}

		if(count == 1) {
			System.out.println("First non repeating character is : " + ch);
			found = true;
			break;
		}
	}
	
	
	if(!found) {
		System.out.println(" No non-repeating character is found");
	}
	}
}
