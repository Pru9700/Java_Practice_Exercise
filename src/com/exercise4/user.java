	package com.exercise4;
	
	import java.util.Scanner;
	
	public class user {
	
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Bank");
			String bank = sc.nextLine();
			Bank b;
			if(bank.equalsIgnoreCase("SBI")) {
				b=new SBI();
				while(true) {
				System.out.println("Enter Operation");
				String op = sc.nextLine();
				
				if(op.equalsIgnoreCase("deposit")) {
					System.out.println("Enter the amount");
					double amount =sc.nextDouble();
					b.deposit(amount);
					b.checkbalance();
	
				}
				else if(op.equalsIgnoreCase("withdraw")) {
					System.out.println("Enter the amount");
					double amount =sc.nextDouble();
					b.withdraw(amount);
					b.checkbalance();
				}
				else if(op.equalsIgnoreCase("checkbalance")) {
					b.checkbalance();
					break;
				}
				else {
					System.out.println("InvalidOperation");
				}
			}
			}
			else if(bank.equalsIgnoreCase("HDFC")) {
				b=new HDFC();
				while(true) {
				System.out.println("Enter Operation");
				String op = sc.nextLine();
				
				if(op.equalsIgnoreCase("deposit")) {
					System.out.println("Enter the amount");
					double amount =sc.nextDouble();
					b.deposit(amount);
					b.checkbalance();
				}
				else if(op.equalsIgnoreCase("withdraw")) {
					System.out.println("Enter the amount");
					double amount =sc.nextDouble();
					b.withdraw(amount);
					b.checkbalance();
				}
				else if(op.equalsIgnoreCase("checkbalance")) {
					b.checkbalance();
					break;
				}
				else {
					System.out.println("InvalidOperation");
				}
			}
			}
			else {
				System.out.println("Invalid bank");
			}
			sc.close();
		}
	}
