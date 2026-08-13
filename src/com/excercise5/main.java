//employee type
package com.excercise5;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		while(true) {
		System.out.println("Enter Employee type");
		String emptype =s.nextLine();
		Developer d = new Developer();
		Work w=d;
		Salary sa=d;
Tester t = new Tester();
Work w1=t;
Salary sa1=t;
		if(emptype.equalsIgnoreCase("developer")) {
			
			System.out.println("Enter Opertaion");
			String op=s.nextLine();

			if(op.equalsIgnoreCase("work")) {
				w.doWork();

			}
			else if(op.equalsIgnoreCase("salary")) {
				sa.getSalary();

			}
			else {
				System.out.println("Enter valid operation");

			}

		}
		else if(emptype.equalsIgnoreCase("tester")) {
			
			System.out.println("Enter the operation");
			String op = s.nextLine();
			if(op.equalsIgnoreCase("work")) {
				w1.doWork();
			}
			else if(op.equalsIgnoreCase("salary")) {
				sa1.getSalary();
			}
			else if(op.equalsIgnoreCase("exit")) {
				break;
			}
			else {
				System.out.println("Enter valid operation");
			}
			
		}
		else {
			System.out.println("Enter valid employee type");
		}
	}
	}
}
