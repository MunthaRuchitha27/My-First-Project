package com.javapractice;

public class Pattern1 {

	public static void main(String[] args) {
		 int n = 3;   // middle number

	        for (int i = 1; i <= n; i++) {

	            // left spaces
	            for (int s = 1; s < i; s++) {
	                System.out.print("  ");
	            }

	            // left number
	            System.out.print(i);

	            // middle spaces
	            for (int s = 1; s <= 2 * (n - i); s++) {
	                System.out.print("  ");
	            }

	            // right number (avoid duplicate in middle)
	            if (i != n) {
	                System.out.print(i);
	            }

	            System.out.println();
	        }

	        // bottom part
	        for (int i = n - 1; i >= 1; i--) {

	            for (int s = 1; s < i; s++) {
	                System.out.print("  ");
	            }

	            System.out.print(i);

	            for (int s = 1; s <= 2 * (n - i); s++) {
	                System.out.print("  ");
	            }

	            System.out.print(i);

	            System.out.println();
	        }
	    }
	}