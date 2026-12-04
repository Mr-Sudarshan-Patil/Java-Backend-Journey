package com.Inheritance;

public class ElectronicProduct extends Product{
	public int warrenty;
	
	ElectronicProduct(String pName, String type, int price, int warrenty){
		super(pName, type, price);
		this.warrenty = warrenty;
	}
	
	public void printElectronicProdDetails() {
		printProductDetails();
		System.out.println("Warrenty: " + warrenty + "Years");
	}
}
