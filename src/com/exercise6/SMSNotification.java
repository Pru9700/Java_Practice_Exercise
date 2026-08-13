package com.exercise6;

public class SMSNotification implements Notification{

	@Override
	public void sendMessage(String message) {
		System.out.println("Sms sent = "+message);
	}

}
