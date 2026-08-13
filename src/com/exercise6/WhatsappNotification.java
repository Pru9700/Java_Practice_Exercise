package com.exercise6;

public class WhatsappNotification implements Notification{

	@Override
	public void sendMessage(String message) {
		System.out.println("Whatsapp message sent = "+message);
	}

}
