package com.collections.set;

import java.util.HashSet;

public class HashSetExp8 {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 20, 50};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {

            if (!set.add(num)) {
                System.out.println("First repeated element: " + num);
                break;
            }
        }

	}

}
