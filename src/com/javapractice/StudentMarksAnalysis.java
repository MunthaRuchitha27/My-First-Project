package com.javapractice;

import java.util.Scanner;

public class StudentMarksAnalysis {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner (System.in);
		
		  
		//read number of students
		System.out.print("Enter number of students: ");
		int n=sc.nextInt();
		
		int[] marks=new int[n];
		int sum=0;
		
		//read marks
		System.out.println("Enter marks(out of 100):");
		for (int i=0; i<n; i++) {
			marks [i] = sc.nextInt();
			sum += marks[i];
			
		}
		
		
		//display all marks
		System.out.println("\nStudent Marks:");
		for(int i=0;i<n; i++) {
			System.out.print(marks[i] +" ");
			
		}
		//find highest and lowest marks
		int highest = marks[0];
		int lowest = marks[0];
		
		for (int i=0; i<n; i++) {
			if (marks[i] > highest)
				highest = marks[i];
			if(marks[i] < lowest)
				lowest = marks[i];
			}
		
		System.out.println("\nHighest Marks: " + highest);
		System.out.println("Lowest Marks: " + lowest);
		
		
		//calculate average marks
		double average = (double) sum / n;
		System.out.println("Average Marks: " + average);
		
		//count categories
		int excellent = 0, verygood=0, good=0, needImprovement=0;
		
		for (int i=0; i<n; i++) {
		if (marks[i] >= 90 && marks[i] <= 100)
			excellent++;
		else if (marks[i] >= 75 && marks[i] <= 89)
			verygood++;
		else if (marks[i] >= 50 && marks[i] <= 74)
			good++;
		else
			needImprovement++;
		}
	
		System.out.println("\nCategory Count:");
		System.out.println("90-100 (Excellent):" + excellent);
		System.out.println("75-89 (verygood):" + verygood);
		System.out.println("50-74 (good):" + good);
		System.out.println("Below 50 (need improvement):" + needImprovement);
		
		//display student above average
		System.out.println("\nStudent scoring above average:");
		for (int i=0; i<n; i++) {
			if (marks[i] > average)
				System.out.print(marks[i] + " ");
			
		}
		  
		//display marks in reverse order
		System.out.println("\n\nMarks in reverse order:");
		for (int i=n; i>=0; i--) {
			System.out.print(marks[i] +" ");
			
		}
		sc.close();

	}

}
