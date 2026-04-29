package com.javapractice;

import java.util.ArrayList;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		
	
	ArrayList<Integer>list = new ArrayList<>();
	list.add(10);
	list.add(20);
	list.add(10);
	list.add(30);
	list.add(40);
	list.add(20);
	list.add(60);
	list.add(10);
	
	ArrayList<Integer> result = new ArrayList<>();
	for(int num: list) {
		if(!(result.contains(num))) {
			result.add(num);
		}
	}
	System.out.println(result);

}
}
