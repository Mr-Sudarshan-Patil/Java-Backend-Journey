package com.collections.set;

import java.util.HashSet;

public class HashSetExp5 {

	public static void main(String[] args) {
		/*
		 * Q2. Check whether an element exists
		 * 
		 * Given a HashSet, check whether the number 30 exists. HashSet<Integer> set =
		 * new HashSet<>();
		 * 
		 * set.add(10); set.add(20); set.add(30); set.add(40);
		 */

		HashSet<Integer> set = new HashSet<>();

		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);

		System.out.println(set);
		int num = 30;
		if (set.contains(num)) { // O(1);
			System.out.println("Yes, Number " + num + " Exist in HashSet");
		} else {
			System.out.println("Not exist in HashSet");
		}

	}

}
