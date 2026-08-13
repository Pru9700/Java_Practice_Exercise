package com.InterfaceExercise2;

import java.util.Scanner;

public class CreditCard implements payment{

	@Override
	public void pay(double amount) {
		System.out.println("Paid"+amount +"using credit card");
	}

}
