package com.kodewal.practice1;

public class UpiPayment extends PaymentMgmt {

	@Override
	public void doPayment() {
		System.out.println("Upi Payment");
		
	}
	
	public void checkUpiId() {
		System.out.println("Checking the upi id");
	}

}
