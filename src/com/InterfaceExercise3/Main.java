package com.InterfaceExercise3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your choice");
		String choice = sc.nextLine();
		Shape s;
		if(choice.equalsIgnoreCase("Circle")) {
			System.out.println("Enter radius");
			float r = sc.nextFloat();
			s = new circle(r);
			s.area();
			s.perimeter();
		}
		else if(choice.equalsIgnoreCase("Rectangle")) {
			System.out.println("Enter Length");
			float length = sc.nextFloat();
			System.out.println("Enter Width");
			float width = sc.nextFloat();
			s = new Rectangle(length,width);
			s.area();
			s.perimeter();
		}
		else if(choice.equalsIgnoreCase("Square")) {
			System.out.println("Enter Side");
			float si = sc.nextFloat();
			s = new Square(si);
			s.area();
			s.perimeter();
		}
		else {
			System.out.println("Invalid Choice");
		}
	}

}
