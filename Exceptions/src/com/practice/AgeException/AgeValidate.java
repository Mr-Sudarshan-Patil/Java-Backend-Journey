package com.practice.AgeException;

public class AgeValidate {

	public static void main(String[] args) {
		System.out.println("Start the main");
		int age = 3;
		boolean result = false;
		try {
			result = validateAge(age);			
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println(e);
		}
		
		if(result) {
			System.out.println("elisible for vote");
		}
		
		System.out.println("End the main");
	}
	
	public static boolean validateAge(int age) throws AgeNotValidException {
		if(age > 18) {
			return true;
		} else {
			throw new AgeNotValidException("Not eligible for vote");
		}
	}

}
