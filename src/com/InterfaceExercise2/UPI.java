package com.InterfaceExercise2;

public class UPI implements payment {

	@Override
	public void pay(double amount) {
		System.out.println("Paid"+amount +"using UPI");	
	}

}
