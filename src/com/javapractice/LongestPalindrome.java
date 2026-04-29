package com.javapractice;

public class LongestPalindrome {

	public static  String longestPalindrome(String str) {
		String longest="";
		
		for(int i=0; i<str.length(); i++){
			for (int j = i+1; j<=str.length(); j++) {
				String sub = str.substring(i,j);
				if(isPalindrome(sub) && sub.length() > longest.length()) {
					longest= sub;
				}
				}
			}
		 return longest;
		
		}
	public static boolean isPalindrome(String s) {
		int left = 0,right = s.length() - 1;
		while (left < right) {
			if(s.charAt(left)!=s.charAt(right)) {
				return false;
				
			}
			
			left++;
			right--;
			
		}
		return true;
		
		
	}
	public static void main(String[] args) {
		String input ="forgeeksskeegfor";
		System.out.println("longest Palindrome:" + longestPalindrome(input));

	}

}
