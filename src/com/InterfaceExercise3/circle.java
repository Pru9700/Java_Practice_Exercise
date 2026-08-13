package com.InterfaceExercise3;

public class circle implements Shape{
float r;
public circle(float r) {
	this.r=r;
}
	@Override
	public void area() {
		double area = Math.PI*(r*r);
System.out.println("Area of Circle = "+area);		
	}

	@Override
	public void perimeter() {
		double peri = 2*Math.PI*r;
System.out.println("Perimeter Of Circle = "+peri);		
	}

}
