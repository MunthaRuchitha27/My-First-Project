package com.javapractice;

public class CustomException1 {

	public static void main(String[] args) {

		int balance = 5000;
		int amount = 1500; // change to test

		try {
			if (amount <= 0) {
				throw new InvalidAmountException("Invalid amount");
			}

			if (amount > balance) {
				throw new InsufficientAmountException("Insufficient balance");
			}

			balance = balance - amount;
			System.out.println("Transaction successful");

		} catch (InvalidAmountException e) {
			System.out.println(e.getMessage());

		} catch (InsufficientAmountException e) {
			System.out.println(e.getMessage());
		}
	}

}
