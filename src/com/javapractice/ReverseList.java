package com.javapractice;

import java.util.ArrayList;
import java.util.List;

public class ReverseList {

	public static void main(String[] args) {
		List <Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		
		System.out.println("Original List : " + list);
		
		List <Integer> reversed = new ArrayList<>();
		
		for (int i = list .size()-1 ; i>=0; i--) {
			reversed.add(list.get(i));
		}

		System.out.println("Reversed List : " + reversed);
		
	}

}
