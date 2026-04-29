package com.javapractice;

public class FirstNonRepeatingChar {

	public static void main(String[] args) {
		String input = "programming";
		boolean found = false;
		
		for(int i=0 ; i<input.length(); i++) {
			char ch = input.charAt(i);
			int count = 0;
			
			
			//count how many times ch appears
			for(int j=0 ; j<input.length() ; j++) {
				if(ch == input.charAt(j)) {
				count++;
				
			}
		}
		
		//if count is 1  first non-repeating 
		
		if(count == 1) {
			System.out.println("First non repeating character is : " + ch);
			found = true;
			break;
		}
		}

	if(!found) {
		System.out.println("No non-repeating character found");
	}
	}
}
