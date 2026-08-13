package com.exercise4;

import java.util.Scanner;

public class user {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Bank");
		String bank = sc.nextLine();
		Bank b;
		if(bank.equalsIgnoreCase("SBI")) {
			System.out.println("Enter Operation");
			String op = sc.nextLine();
			if(op.equalsIgnoreCase("deposit")) {
				System.out.println("Enter the amount");
				double amount =sc.nextDouble();
				b=new SBI();
				b.deposit(amount);
				b.Checkbalance();
				
			}
			else if(op.equalsIgnoreCase("withdraw")) {
				System.out.println("Enter the amount");
				double amount =sc.nextDouble();
				b=new SBI();
				b.withdraw(amount);
				b.Checkbalance();
			}
			else if(op.equalsIgnoreCase("checkbalance")) {
				System.out.println("Available balance");
				b=new SBI();
				b.Checkbalance();
			}
			else {
				System.out.println("InvalidOperation");
			}
		}
		else if(bank.equalsIgnoreCase("HDFC")) {
			System.out.println("Enter Operation");
			String op = sc.nextLine();
			if(op.equalsIgnoreCase("deposit")) {
				System.out.println("Enter the amount");
				double amount =sc.nextDouble();
				b=new HDFC();
				b.deposit(amount);
				b.Checkbalance();
				
			}
			else if(op.equalsIgnoreCase("withdraw")) {
				System.out.println("Enter the amount");
				double amount =sc.nextDouble();
				b=new HDFC();
				b.withdraw(amount);
				b.Checkbalance();
			}
			else if(op.equalsIgnoreCase("checkbalance")) {
				
				b=new HDFC();
				b.Checkbalance();
			}
			else {
				System.out.println("InvalidOperation");
			}
		}
		else 
			System.out.println("Invalid bank");
	}

}
