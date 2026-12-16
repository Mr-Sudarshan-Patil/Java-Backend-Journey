package com.iterator;
import java.util.*;
public class Driver {
	public static void main(String args[]) {
		List<String> list1 = new ArrayList<String>();
		list1.add("Banglore");
		list1.add("Pune");
		list1.add("Nandurbar");
		list1.add("Nashik");
		
//		
//		System.out.println(list1);
//		
		
		for(String cities: list1) {
			System.out.println(cities);
			list1.remove("Pune");
		}
		
		System.out.println(list1);
//		Iterator<String> itr = list1.iterator();
//		System.out.println(itr);
//		
//		while(itr.hasNext()) {
//			String cities = itr.next();
//			//Below two lines throws the concurrentModificationException
//			//list1.remove(2); //ConcurrentModificationException : gives exception while iterating we modified(add + remove) the element
//			//list1.add("Mumbai");
//			list1.set(1, "Hello");
//			itr.remove(2);
//			System.out.println(cities);
////			System.out.println(itr.hasNext());
//		}
		
		//System.out.println(itr.hasNext());
		
		
 		
	}
}
