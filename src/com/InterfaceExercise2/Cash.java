package com.InterfaceExercise2;

public class Cash implements payment {

	@Override
	public void pay(double amount) {
		System.out.println("Paid"+amount +"using Cash");		
	}

}
