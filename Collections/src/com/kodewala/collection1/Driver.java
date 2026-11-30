package com.kodewala.collection1;

public class Driver {

	public static void main(String[] args) {
		
		//Store the price
		int price[] = {100,200,54, 5000, 4500, 300, 1200};
		
		
		//process the login : to find price above 1000
		for(int currentPrice: price) {
			
			if(currentPrice > 1000) {
				System.out.println(currentPrice);
			}
		}

	}

}
