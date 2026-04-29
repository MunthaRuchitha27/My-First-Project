package com.javapractice;

class Thread1 extends Thread {
	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println(i + "run");

			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
		//			e.printStackTrace();
				System.err.println(e.getMessage());
			}

		}
	}
}

public class ThreadDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Thread t1 = new Thread1();
		t1.start();
        t1.interrupt();
		
		for(int i=0; i<=5; i++) {
			System.out.println(i + "main");
		}

	}

}
