package com.javapractice;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IteratorSet {

	public static void main(String[] args) {
		
		Set<String> names = new HashSet<>();
		
		names.add("Krishna");
		names.add("Radha");
		names.add("Ruchitha");
		names.add("Pavan");
		names.add("Chinnu");
		
		Iterator<String> itr = names.iterator();
		
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}
