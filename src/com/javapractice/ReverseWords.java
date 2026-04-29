package com.javapractice;

public class ReverseWords {

	public static void main(String[] args) {
		String input = "I LOVE JAVA";
		
		String [] words = input.split(" ");
		//String result = "";
		
		for (int i=words.length-1; i>=0; i--) {
			//result+= words[i] + " ";
			System.out.print(words[i] + " ");
		}
		
	

	}

}
