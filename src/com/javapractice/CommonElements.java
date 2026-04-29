package com.javapractice;

import java.util.ArrayList;
public class CommonElements {

	public static void main(String[] args) {
		
		//original lists
		ArrayList<Integer> list1 = new ArrayList<>();
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		
		ArrayList<Integer> list2 = new ArrayList<>();
		
		list2.add(27);
		list2.add(70);
		list2.add(40);
		list2.add(80);
		
		
		
		ArrayList<Integer> list3 = new ArrayList<>();
		

		list3.add(70);
		list3.add(35);
		list3.add(22);
		list3.add(90);
		
		
		ArrayList<Integer>commonList = new ArrayList<>(list1);
		
		commonList.retainAll(list2);
		commonList.retainAll(list3);
		
		if(commonList.isEmpty()) {
			System.out.println("No common element found");
			
		}else {
			System.out.println("Common elements in all three lists:" + commonList);
			
		}
	
		System.out.println("List1 :" + list1);
		System.out.println("List2 :" + list2);
		System.out.println("List3 :" + list3);
	}

}
