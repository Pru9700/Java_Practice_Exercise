package com.InterfaceExercise2;

import java.util.Scanner;

public class Transaction {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter payment method");
String paymentmethod = sc.nextLine();
System.out.println("Enter amount");
double amount = sc.nextDouble();
payment p;
if(paymentmethod.equalsIgnoreCase("Credit Card")) {
	p=new CreditCard();
	p.pay(amount);
}
else if(paymentmethod.equalsIgnoreCase("Cash")) {
	p=new Cash();
	p.pay(amount);
}
else if(paymentmethod.equalsIgnoreCase("UPI")) {
	p=new UPI();
	p.pay(amount);
}
else {
	System.out.println("Invalid payment type");
}
	}

}
