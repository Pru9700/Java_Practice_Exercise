package com.excercise5;

public class Developer implements Work,Salary {

	@Override
	public void getSalary() {
		System.out.println("Developer salary = 60,000");
	}

	@Override
	public void doWork() {
System.out.println("Developer is writing java code");		
	}

}
