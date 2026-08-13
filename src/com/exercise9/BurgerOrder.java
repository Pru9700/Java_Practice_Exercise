package com.exercise9;

public class BurgerOrder implements FoodOrder , Payment {
	String status = "Not Ordered";
	@Override
	public void pay(double amount) {
System.out.println("Payment Successfull = "+amount);		
	}

	@Override
	public double calculateTotal(int quantity) {
		return quantity*150;
	}

	@Override
	public void placeorder() {
		System.out.println("Order Successfull");
		status = "Ordered";
	}

	@Override
	public void cancelorder() {
		System.out.println("Order Successfully Cancelled");
		status = "Cancelled";
	}

	@Override
	public void checkstatus() {
		System.out.println("Current Status = "+status);
	}

}
