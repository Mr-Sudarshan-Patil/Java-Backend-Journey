package com.kodewala.practice1;

public class Driver {

	public static void main(String[] args) {
		Account n = new Account(4000);
		System.out.println(n.getBalance());
		//n.balance = 39999; // it will change the balance and that not the good practice in the application 
		System.out.println(n.getBalance());
		n.setBalance(700);
		System.out.print(n.getBalance());
	}

}
