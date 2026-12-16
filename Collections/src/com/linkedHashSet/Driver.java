package com.linkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<String>();
		
		set.add("BLR");
		set.add("Delhi");
		set.add("GGN");
		set.add("FB");
		set.add("AHM");
		//set.add("HYD");
		set.add("Ea");
		set.add("CH");
		set.add("HYD");
		//set.add("CH");
		System.out.println(set.size());
		System.out.println(set);
		
		System.out.println("FB".hashCode());
		System.out.println("Ea".hashCode());
		
		//[BLR, Delhi, GGN, Fa, AHM, HYD, Ev, CH]

		

	}

}
