package com.kodewal.practice1;

public class Driver {

	public static void main(String[] args) {
		PaymentMgmt p = new UpiPayment();
		p.doPayment();
		
		UpiPayment upi = (UpiPayment) p;
		
		upi.checkUpiId();
		
		PaymentMgmt p1 = new CardPayment();
		p1.doPayment();
		
		CardPayment cp = (CardPayment) p1;
		cp.checkCardNum();

	}

}
