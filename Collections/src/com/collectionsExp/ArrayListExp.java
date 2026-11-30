package com.collectionsExp;

import java.util.ArrayList;

public class ArrayListExp {

	public static void main(String[] args) {
		
		ArrayList<String> students = new ArrayList<String>();
	
		//Collection: List
		//Allows us to duplicate list
		//Maintain in order
		// Allow us to add multiple nulls
		//Arraylist index also start with zero and get value by indes we use get(int index) values
		//Syntax : ArrayList<Type> refName = ArrayList<Type>(); 
		
		students.add("Sudarshan");
		students.add("Sagar");
		students.add("Ajay");
		students.add("Ravi");
		students.add("Chandan");
		students.add("Sudarshan");
		students.add("Sagar");
		System.out.println(students.size());
		//add the multiple nulls
		students.add(null);
		students.add(null);
		System.out.println(students.size()); // give us the list size
		
		System.out.println("get 0 mean access the 0 index element");
		System.out.println(students.contains("Sagar"));
		System.out.println(students.get(0));
		System.out.println(students);

		students.remove("Sagar"); // it will remove 1st number name 
		//Output
		//[Sudarshan, Sagar, Ajay, Ravi, Chandan, Sudarshan, Sagar, null, null]
		
		//Integer ArrayList
		ArrayList<Integer> price = new ArrayList<Integer>();
		
		price.add(100);
		price.add(200);
		price.add(null);
		price.add(300);
		
		System.out.println(price);
	}

}
