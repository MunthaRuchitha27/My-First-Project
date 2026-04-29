package com.javapractice;

import java.util.HashSet;
public class LongestSubstring {

	public static void main(String[] args) {
		String s = "abcabcbd";
		HashSet<Object> set = new HashSet<>();
		String longest ="";
		int left = 0;
		for(int i=0; i<s.length(); i++) {
			while(set.contains(s.charAt(i))) {
				set.remove(s.charAt(left));
				left++;
				
			}
			set.add(s.charAt(i));
			if(i-left+1>longest.length()) {
				
				longest = s.substring(i+1);
				
			}
		}
  
	}

}
