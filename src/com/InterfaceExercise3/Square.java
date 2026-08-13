package com.InterfaceExercise3;

public class Square implements Shape{
float si;
public Square(float si) {
	this.si=si;
}
	@Override
	public void area() {
		float area = si*si;
System.out.println("Area of Square = "+area);		
	}

	@Override
	public void perimeter() {
		float peri = 4*si;
System.out.println("Perimeter Of Square = "+peri);		
	}

}
