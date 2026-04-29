package com.javapractice;

import java.util.ArrayList;
import java.util.List;

public class RepalceEvenIndexs {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(5);
		list.add(10);
		list.add(15);
		list.add(20);
		list.add(25);
		
		for(int i=0; i< list.size(); i+=2) {
			list.set(i, 0);
			
		}
		
		System.out.println("Updated list : " + list);
	}

}
