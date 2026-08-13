package com.InterfaceExercise1;

public class output {

	public static void main(String[] args) {
		Animal animal = new Dog();
		animal.eat();
		animal.sleep();
		animal = new Cat();
		animal.eat();
		animal.sleep();
	}

}
