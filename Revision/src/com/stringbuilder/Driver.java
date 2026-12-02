package com.stringbuilder;
class AccountMgmt
{
	public void doSomething() {
		System.out.println("Hello");
	}
}

class Account extends AccountMgmt
{
	@Override
	public void doSomething() 
	{
		System.out.print("iphone");
	}
}


public class Driver {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Hello");
		
		System.out.println(sb);
		sb.append("word");
		sb.charAt(2);
		System.out.println(sb.reverse());
		System.out.println(sb);
		
		
		Account a = new Account();
		a.doSomething();
		
		final int max = 100;
		int b;
		int max2 =max+1;
	
		System.out.println(max2);
		System.out.println(max);
		
		

	}

}
