package com.collections.set;

import java.util.*;

public class HashSetExp6 {

	public static void main(String[] args) {
		/*
		 * Q4. Find common elements between two arrays int[] arr1 = {1, 2, 3, 4, 5};
		 * int[] arr2 = {3, 4, 5, 6, 7};
		 * 
		 * output: [3, 4, 5]
		 */
		HashSet<Integer> store = new HashSet<Integer>();
		HashSet<Integer> ce = new HashSet<Integer>();
		int[] arr1 = { 1, 2, 3, 4, 5 };
		int[] arr2 = { 3, 4, 5, 6, 7 };

		for (int num : arr1) {
			store.add(num);
		}

		for (int num : arr2) {
			if (store.contains(num)) {
				ce.add(num);
			}
		}

		System.out.println(ce);
	}

}
