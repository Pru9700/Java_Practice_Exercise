package com.exercise6;

public class Emailnotification implements Notification{

	@Override
	public void sendMessage(String message) {
System.out.println("Email sent = "+message);		
	}

}
