package com.exercise7;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc=  new Scanner(System.in);
			System.out.println("Enter Product Name : ");
			String pname = sc.nextLine();
			System.out.println("Enter Product Price");
			double amount=sc.nextInt();
			sc.nextLine();
			OnlineOrder or = new OnlineOrder();
			Payment p =or;
			Order o= or;
			while(true) {
			System.out.println("Enter operation");
			String op=sc.nextLine();
			
			if(op.equalsIgnoreCase("Place")) {
				p.pay(amount);
				o.placeOrder();
				o.checkStatus();
			}
			else if(op.equalsIgnoreCase("Cancel")) {
				o.cancelOrder();
				o.checkStatus();
			}
			else if(op.equalsIgnoreCase("exit")) {
				System.out.println("Exiting.....");
				break;
			}
			else {
				System.out.println("Please enter valid operation");
			}
		}
		sc.close();
	}
}
