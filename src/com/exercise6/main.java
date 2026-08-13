package com.exercise6;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while(true) {
		System.out.println("Enter notification type");
		String nt = sc.nextLine();
		Notification n;
		if(nt.equalsIgnoreCase("email")) {
			System.out.println("Enter Message");
			String message = sc.nextLine();
			n= new Emailnotification();
			n.sendMessage(message);
		}
		else if(nt.equalsIgnoreCase("sms")) {
			System.out.println("Enter Message");
			String message = sc.nextLine();
			n= new SMSNotification();
			n.sendMessage(message);
		}
		else if(nt.equalsIgnoreCase("whatsapp")) {
			System.out.println("Enter Message");
			String message = sc.nextLine();
			n= new WhatsappNotification();
			n.sendMessage(message);
		}
		else if(nt.equalsIgnoreCase("exit")) {
		    System.out.println("Exiting...");
		    break;
		}
		else {
			System.out.println("Enter valid notofication type");
		}
	}
		sc.close();
	}
}
