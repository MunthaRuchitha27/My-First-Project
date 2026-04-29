package com.javapractice;

public  interface  ATMOperations {

	public abstract void createAccount(int acctNo, String name,int pin);
	public abstract  void deposit(int amount);
	public abstract  void withdraw(int amount);
	public abstract  void checkBalance();

	}


