package com.javapractice;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatedElement {

	public static void main(String[] args) {
		int arr[] = {3,7,9,7,5,1,7};
		Set<Integer> set = new HashSet<>();
		
		for(int num : arr) {
			if (set.contains(num)) {
				System.out.println("First Repeated Element:" + num);
				break;
			
			}else {
				set.add(num);
			}
		}
	}

}
