package com.exercise8;

public class Bike implements Ride {
	String status = "Not Booked";
	@Override
	public void bookRide(String pickup, String destination) {
		System.out.println("Ride Booked Successfully");
		System.out.println("Pickup = "+pickup);
		System.out.println("Destination = "+destination);
		status="Ride Booked";
	}

	@Override
	public double calculateFare(double distance) {
		return distance*10;
	}

	@Override
	public void cancelRide() {
		System.out.println("Ride Cancelled Successfully");
		status="Ride Cancelled";
	}

	@Override
	public void rideStatus() {
		System.out.println("current status = "+status);		
	}

}
