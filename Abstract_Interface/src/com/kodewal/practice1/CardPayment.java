package com.kodewal.practice1;

public class CardPayment extends PaymentMgmt{
	@Override
	public void doPayment() {
		System.out.println("Payment doing with cardPayment");
	}
	
	public void checkCardNum() {
		System.out.println("Checking the card number");
	}
}
