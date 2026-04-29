package com.javapractice;

public class CreditCardPayment extends Payment {
	

	public CreditCardPayment(String transactionId, double amount) {
		super (transactionId,amount);
	}
	
	@Override
	public void processPayment() {
	System.out.println("Processing Credit Card Payment");
	System.out.println("Transaction ID: " + transactionId);
	System.out.println("Amount: " + amount);
		
		
		
	}

}
