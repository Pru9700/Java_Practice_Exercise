package com.InterfaceExercise3;

public class Rectangle implements Shape{
float length;
float width;
public  Rectangle(float length,float width) {
	this.length=length;
	this.width=width;
}
	@Override
	public void area() {
		float area= length*width;
System.out.println("Area of Rectangle = " +area);		
	}

	@Override
	public void perimeter() {
		float peri =2*(length+width);
System.out.println("Perimeter Of Rectangle = " +peri);		
	}

}
