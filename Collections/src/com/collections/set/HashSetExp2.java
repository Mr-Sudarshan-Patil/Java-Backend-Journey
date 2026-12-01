package com.collections.set;


class Person
{
	
}
public class HashSetExp2 {

	public static void main(String[] args) {
		String city1 = "BNG";
		String city2 = "BNG";
		String city3 = "Nandurbar";
		
		int hash1 = city1.hashCode();
		int hash2 = city2.hashCode();
		int hash3 = city3.hashCode();
		
		System.out.println(hash1);
		System.out.println(hash2);
		System.out.println(hash3);
		
		
		//Object
		Person p1 = new Person();
		Person p2 = new Person();
		
		System.out.println("Obj1 : " + p1.hashCode());
		System.out.println("Obj2 : " + p2.hashCode());
		
	}

}
