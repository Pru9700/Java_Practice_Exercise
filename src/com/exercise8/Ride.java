package com.exercise8;

public interface Ride {
	public void bookRide(String pickup,String destination);
	double calculateFare(double distance);
	public void cancelRide();
	public void rideStatus();
}
