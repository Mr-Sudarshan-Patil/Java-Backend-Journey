package com.collections.set2;

import java.util.*;

public class Driver {
	public static void main(String args[]) {
		Set<String> set = new HashSet<String>();

		set.add("BLR"); //9
		set.add("Delhi"); //1
		set.add("Mumbai"); //13
		set.add("Hydrabad");
		set.add("Ahemdabad");
		set.add("Nandurabr");
		set.add(null);
		
		System.out.println(set);
		
		int hash1 = 65865;
		int hash2 = 65915329;
		int hash3 = -1979161523;
		
		System.out.println(hash1 & 15);
		System.out.println(hash2 & 15);
		System.out.println(hash3 & 15);
		
//		9
//		1
//		13
		
		int spreadHash1 = hash1 ^ (hash1 >>> 16);
		int spreadHash2 = hash2 ^ (hash2 >>> 16);
		int spreadHash3 = hash3 ^ (hash3 >>> 16);
		
		System.out.println(spreadHash1 & 15);
		System.out.println(spreadHash2 & 15);
		System.out.println(spreadHash3 & 15);
		/*
		13
		8
		12
		*/
	}

}
