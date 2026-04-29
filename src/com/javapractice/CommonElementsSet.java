package com.javapractice;

import java.util.HashSet;
import java.util.Set;

public class CommonElementsSet {

	public static void main(String[] args) {
		
		Set<Integer>set1 = new HashSet<>();
		
		set1.add(10);
		set1.add(30);
		set1.add(20);
		set1.add(25);
		set1.add(50);
		
		
		Set<Integer>set2 = new HashSet<>();
		set2.add(40);
		set2.add(45);
		set2.add(30);
		set2.add(20);
		set2.add(60);
		
		set1.retainAll(set2);
		
	System.out.println(set1);
	}

}
