package com.javapractice;

public class UniqueCharacters {
	public static void main(String[] args) {
	String input = "Programming";
	
	for(int i=0 ; i<input.length(); i++) {
		char ch = input.charAt(i);
		int count = 0;
	
	
	for(int j=0 ; j<input.length(); j++) {
		if (ch == input.charAt(j)) {
			count++;
		}
		
	}
	if(count== 1) {
	System.out.print(ch + " ");
	
	}
	}
	
}

}
