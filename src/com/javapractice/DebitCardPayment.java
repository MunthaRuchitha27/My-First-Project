package com.javapractice;

public class DebitCardPayment  extends Payment 
{

	public DebitCardPayment(String transactionId, double amount) {
		super (transactionId, amount);
	}
	
	@Override
	public void processPayment() {
		System.out.println("Processing Debit Card Payment");
		System.out.println("Transaction ID: " + transactionId);
		System.out.println("Amount: " + amount);
		
	}

}
