package com.javapractice;

//public class ThreadDemo1 {
//Thread class
	class TableThread extends Thread{
		int number;
		
		//constructor
		TableThread(int number){
			this.number = number;
			
		}
	
		//run method
		public void run() {
			//System.out.println("Table of" + number + ":");
			for(int i=1; i<=10; i++) {
				System.out.println(number + "x" + i + "=" +(number*i));
			
				
			}
			System.out.println();
		
		}
		
	}

	//Main class 
	public class ThreadDemo1 {
	
		public static void main (String[] args) {
			
			//creating Thread
			
			//ThreasDemo1 obj = new ThreasDemo1();
			
			TableThread t1 = new TableThread(2); //thread 1
			
			TableThread t2 = new TableThread(3); //thread 2
			
			TableThread t3 = new TableThread(5); //thread 3
			
			//starting threads
			t1.start();
			t2.start();
			t3.start();
	}

	}




