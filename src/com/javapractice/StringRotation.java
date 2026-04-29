package com.javapractice;

public class StringRotation {

	public static void main(String[] args) {
		String s1="abcde";
		String s2="cdeab";
		
		if(s1.length() == s2.length() && (s1 + s2).contains(s2)) {
			System.out.println("True");
		}else {
			System.out.println("False");
		}
		
	}

}
