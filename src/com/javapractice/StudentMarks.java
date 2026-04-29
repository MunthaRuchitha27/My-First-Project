package com.javapractice;

import java.util.Scanner;

public class StudentMarks {

	public static void main(String[] args) {
		

		Scanner sc = new Scanner(System.in);
		
		int marks[] = new int[10];
		int sum = 0;
		
		//taking input
		System.out.println("Enter 10 student marks:");
		for (int i=0; i<10; i++) {
			marks [i] = sc.nextInt();
			sum = sum + marks[i];
			
		}
		
		//print all marks
		System.out.println("\nAll Marks:");
		for(int i=0; i<10; i++) {
			System.out.print(marks[i] + " " );
			
		}
		
		//find maximum and minimum
		int max = marks[0];
		int min = marks[0];
		
		for(int i=1; i<10; i++) {
			if(marks[i] < max) {
				max= marks[i];
				
			}
			if (marks[i] < min) {
				min=marks[i];
				
			}
		}
		
		System.out.println("\nmaximum Marks:" +max);
		System.out.println("Minimum Marks:" + min);
		
		//calculate average
		double average = (double)sum/10;
		System.out.println("Average: " + average);
		
		//count above average
		int count = 0;
		for(int i=0; i<10; i++) {
			if(marks[i] > average) {
				count++;
				
			}
		}
		
		System.out.println("Students above average: " + count);
		
		//bubble sort ascending
		for(int i=0; i<9; i++) {
			for(int j=0; j<9; j++) {
				if(marks[j] > marks[j+1]) {
					int temp =marks[j];
					marks[j] = marks[j+1];
					marks[j+1]=temp;
					
				}
			}
			
		}
		
		//print sorted array
		System.out.println("Sorted Marks Ascending:");
		for (int i=0 ; i<10; i++) {
			System.out.print(marks[i] + " ");
			
		}
		
		sc.close();
	}

}
