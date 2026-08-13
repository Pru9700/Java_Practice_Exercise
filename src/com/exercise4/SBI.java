package com.exercise4;

public class SBI implements Bank {
	double SBIbalance =10000;
	@Override
	public void deposit(double amount) {
		SBIbalance=SBIbalance+amount;
		System.out.println("Amount Deposited "+amount);
		}

	@Override
	public void withdraw(double amount) {
		
		if(amount<=SBIbalance) {
			SBIbalance = SBIbalance-amount;
		
		System.out.println("Amount Withdrawn Successfully"+amount);
		}
		else {
			System.out.println("Insufficient Amount");
		}
		}

	@Override
	public void checkbalance() {
		System.out.println("Current balance = "+SBIbalance);
	}

}
