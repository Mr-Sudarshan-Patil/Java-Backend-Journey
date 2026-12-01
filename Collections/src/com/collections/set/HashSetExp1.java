package com.collections.set;

import java.util.HashSet;

public class HashSetExp1 {

	public static void main(String[] args) {
		HashSet<String> cities = new HashSet<String>();
		
		//Unordered
		cities.add("BNG");
		cities.add("Nandurbar");
		cities.add("Pune");
		cities.add("BNG"); // HashSet Not allows duplicates
		cities.add("Mumbai");
		//The time complexity of incertion and deletion is O(1);
		System.out.println(cities);
		
		

	}

}
