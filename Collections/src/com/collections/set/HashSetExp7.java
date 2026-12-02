package com.collections.set;

import java.util.HashSet;

public class HashSetExp7 {

	public static void main(String[] args) {
		/*
		 * Q6. Check if two arrays have the same unique elements int[] arr1 = {1, 2, 2,
		 * 3}; int[] arr2 = {3, 2, 1};
		 * 
		 * 
		 * Expected output: true
		 */
		
		
		int[] arr1 = {1, 2, 2, 3}; 
		int[] arr2 = {3, 2, 1};
		
		HashSet<Integer> el = new HashSet<Integer>();
		
		for(int num : arr1) {
			el.add(num);
		}
		
		boolean isCheckAllElement = true;
		
		for(int num : arr2) {
			if(!el.contains(num)) {
				isCheckAllElement = false;
			}
		}
		
		System.out.println(isCheckAllElement);
		}
		
	}


