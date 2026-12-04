package com.upanddowncasting;


class Parent
{
	void m1() {
		System.out.println("Parent m1");
	}
	
	void m2() {
		System.out.println("Parent m2");
	}
}

class Child extends Parent
{
	void m1() {
		System.out.println("Child m1");
	}
	
	void m3() {
		System.out.println("Child m3");
	}
	
}
public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent p = new Parent();
		p.m1();
		p.m2();
		

		System.out.println("===Upcasting==");
		
		Parent p1 = new Child();
		p1.m1();
		p1.m2();
		//p1.m3(); ==> compile time it will chech the parent
		
		
		System.out.println("===Downcasting==");
	
		Child c = (Child) p1; // child class methods access 
		
		c.m1();
		c.m3();
		
		System.out.println("Normal Child Object");
		
		Child c1 = new Child();
		
		c.m1();
		c.m3();
		
	}

}
