package com.collections.set;

import java.util.*;
//Q1. Remove duplicates from an array

//Given an array, print only unique elements using HashSet.

public class HashSetExp4 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 2, 3, 4, 4, 5 };
		HashSet<Integer> uniqeNo = new HashSet<Integer>();

		for (int num : arr) {
			uniqeNo.add(num);
		}

		for (int num1 : uniqeNo) {
			System.out.print(num1 + " "); // 1 2 3 4 5
		}
		System.out.println();
		System.out.println(uniqeNo);

	}

}
