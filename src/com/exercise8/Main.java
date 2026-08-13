package com.exercise8;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Ride Type");
		String rtype= sc.nextLine();
		Ride r;

		if(rtype.equalsIgnoreCase("Bike")) {
			System.out.println("Enter Pickup");
			String pickup = sc.nextLine();
			System.out.println("Enter Destination");
			String destination = sc.nextLine();
			r = new Bike();
			while(true) {
				System.out.println("Enter the operation");
				String op= sc.nextLine();
				if(op.equalsIgnoreCase("book")) {
					r.bookRide(pickup, destination);
				}
				else if(op.equalsIgnoreCase("fare")) {
					System.out.println("Enter Distance = ");
					double distance =sc.nextDouble();
					double fare = r.calculateFare(distance);
					sc.nextLine();
					System.out.println("Calculate fare - "+fare);
				}
				else if(op.equalsIgnoreCase("Cancel")) {
					r.cancelRide();
				}
				else if(op.equalsIgnoreCase("status")) {
					r.rideStatus();
				}
				else if(op.equalsIgnoreCase("exit")) {;
				System.out.println("Exiting....");
				break;
				}
				else {
					System.out.println("Enter valid operator");
				}
			}
		}
		else if(rtype.equalsIgnoreCase("Car")) {
			System.out.println("Enter Pickup");
			String pickup = sc.nextLine();
			System.out.println("Enter Destination");
			String destination = sc.nextLine();
			r = new Car();
			while(true) {
				System.out.println("Enter the operation");
				String op= sc.nextLine();
				if(op.equalsIgnoreCase("book")) {
					r.bookRide(pickup, destination);
				}
				else if(op.equalsIgnoreCase("fare")) {
					System.out.println("Enter Distance = ");
					double distance =sc.nextDouble();
					double fare = r.calculateFare(distance);
					sc.nextLine();
					System.out.println("Calculate fare - "+fare);
				}
				else if(op.equalsIgnoreCase("Cancel")) {
					r.cancelRide();
				}
				else if(op.equalsIgnoreCase("status")) {
					r.rideStatus();
				}
				else if(op.equalsIgnoreCase("exit")) {;
				System.out.println("Exiting....");
				break;
				}
				else {
					System.out.println("Enter valid operator");
				}
			}
		}
		else if(rtype.equalsIgnoreCase("Auto")) {
			System.out.println("Enter Pickup");
			String pickup = sc.nextLine();
			System.out.println("Enter Destination");
			String destination = sc.nextLine();
			r = new Auto();
			while(true) {
				System.out.println("Enter the operation");
				String op= sc.nextLine();
				if(op.equalsIgnoreCase("book")) {
					r.bookRide(pickup, destination);
				}
				else if(op.equalsIgnoreCase("fare")) {
					System.out.println("Enter Distance = ");
					double distance =sc.nextDouble();
					double fare = r.calculateFare(distance);
					sc.nextLine();
					System.out.println("Calculate fare - "+fare);
				}
				else if(op.equalsIgnoreCase("Cancel")) {
					r.cancelRide();
				}
				else if(op.equalsIgnoreCase("status")) {
					r.rideStatus();
				}
				else if(op.equalsIgnoreCase("exit")) {;
				System.out.println("Exiting....");
				break;
				}
				else {
					System.out.println("Enter valid operator");
				}
			}
		}
		else {
			System.out.println("Enter valid ride type");
		}
		sc.close();

	}

}
