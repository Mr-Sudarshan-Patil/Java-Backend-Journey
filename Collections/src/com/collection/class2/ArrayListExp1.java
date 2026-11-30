package com.collection.class2;

import java.util.ArrayList;
public class ArrayListExp1 {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		
		
		int totalElement = Integer.parseInt(args[0]);
		
		for(int index = 1; index <= totalElement; index++) {
			list.add("Someelement_"+index);
		}
		System.out.println(list);
		System.out.println("Total Elements are " + list.size());

	}

}
