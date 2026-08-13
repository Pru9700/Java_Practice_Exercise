package com.exercise7;

public class OnlineOrder implements Payment,Order {
	String status = "Pending";
	@Override
	public void placeOrder() {
		System.out.println("Order Placed Successfully");
		status = "placed";
	}

	@Override
	public void cancelOrder() {
		System.out.println("Order Cancelled Successfully");	
		status = "cancelled";
	}

	@Override
	public void pay(double amount) {
		System.out.println("Payment Successfull = "+amount);
	}

	@Override
	public void checkStatus() {
		System.out.println("Current Status = "+status);		
	}

}
