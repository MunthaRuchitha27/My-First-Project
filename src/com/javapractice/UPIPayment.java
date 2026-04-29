package com.javapractice;

public class UPIPayment extends Payment
{

	public UPIPayment(String transactionId, double amount) {
		super (transactionId, amount);
		
	}
	
	@Override
	public void processPayment() {
		System.out.println("Processing UPI Payment");
		System.out.println("Transaction ID: "+ transactionId);
		System.out.println("Amount: "+ amount);
	}

}
