package com.excercise5;

public class Tester implements Work,Salary {

	@Override
	public void getSalary() {
		System.out.println("Tester salary = 50,000");
	}

	@Override
	public void doWork() {
		System.out.println("Tester is testing application");
	}

}
