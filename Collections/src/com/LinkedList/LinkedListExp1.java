package com.LinkedList;
//
//1. Reverse a Linked List
//- Given the head of a singly linked list, reverse the list.
//- Example: 1 → 2 → 3 → 4 → NULL
//- Output: 4 → 3 → 2 → 1 → NULL
import java.util.LinkedList;
public class LinkedListExp1 {

	public static void main(String[] args) {
		LinkedList<Integer> nums = new LinkedList<Integer>();
		LinkedList<Integer> rev = new LinkedList<Integer>();
		for(int i=1; i<5; i++) {
			nums.add(i);
		}
		nums.add(null);
		
		System.out.print(nums);
		
		//
		System.out.println(nums.size());
		for(int j=nums.size()-1; j>=0; j--) {
			rev.add(nums.get(j));
		}

		System.out.println(rev);
	}

}
