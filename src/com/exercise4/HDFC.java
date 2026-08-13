package com.exercise4;

public class HDFC implements Bank {
	double HDFCbalance =20000;
	@Override
	public void deposit(double amount) {
		HDFCbalance=HDFCbalance+amount;
		System.out.println("Amount Deposited "+amount);
		}

	@Override
	public void withdraw(double amount) {
		if(amount<=HDFCbalance) {
			HDFCbalance = HDFCbalance-amount;
		
		System.out.println("Amount Withdrawn Successfully"+amount);
		}
		else {
			System.out.println("Insufficient Amount");
		}
	}

	@Override
	public void Checkbalance() {
		System.out.println("Current balance"+HDFCbalance);
	}

}
