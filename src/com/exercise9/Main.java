package com.exercise9;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Food type");
		String ftype = sc.nextLine();
		System.out.println("Enter Quantity");
		int quan = sc.nextInt();
		sc.nextLine();
		FoodOrder fo;
		Payment P;
		if(ftype.equalsIgnoreCase("pizza")) {
			fo = new PizzaOrder();
			P=new PizzaOrder();
		}
		else if(ftype.equalsIgnoreCase("burger")) {
			fo = new BurgerOrder();
			P=new BurgerOrder();
		}
		else if(ftype.equalsIgnoreCase("biryani")) {
			fo = new BiryaniOrder();
			P=new BiryaniOrder();
		}
		else {
			System.out.println("Enter valid food type");
			return;
		}
		while(true) {
			System.out.println("Enter the operation");
			String op = sc.nextLine();
			if(op.equalsIgnoreCase("book")) {
				fo.placeorder();
			}
			else if(op.equalsIgnoreCase("pay")) {
				System.out.println("Enter Total amount");
				double amount = sc.nextDouble();
				sc.nextLine();
				P.pay(amount);
			}
			else if(op.equalsIgnoreCase("status")) {
				fo.checkstatus();
			}
			else if(op.equalsIgnoreCase("Total")) {
				double tot = fo.calculateTotal(quan);
				System.out.println("Total = "+tot);
			}
			else if(op.equalsIgnoreCase("cancel")) {
				fo.cancelorder();
			}
			else if(op.equalsIgnoreCase("exit")) {
				System.out.println("Exiting.....");
				break;
			}
			else {
				System.out.println("Enter valid operation");
			}
		}
		sc.close();
	}
}
