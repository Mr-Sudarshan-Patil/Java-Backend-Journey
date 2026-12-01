package com.LinkedList;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) 
	{	
		LinkedList<String> list = new LinkedList<String>();
		list.add("Bng");
		list.add("Ch");
		list.add("Hydrabad");
		list.add("Mumbai");
		list.add("Mumbai");
		
		list.remove(2);
		list.add(3, "Nandurbar");
		System.out.println(list);
	}

}
