package com.collections.set;

import java.util.HashSet;

public class HashSetExp9 {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 20, 50,50};

        HashSet<Integer> set = new HashSet<>();
        
        for(int num: arr) {
        		if(set.add(num)) {
        			System.out.println("Uniqe added: " + num);
        		}else {
        			System.out.println("Duplicate catch: " + num);
        		}
        }

	}

}
