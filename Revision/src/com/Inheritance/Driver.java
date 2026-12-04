package com.Inheritance;

public class Driver {

	public static void main(String[] args) {
		Product p = new Product("Tshirt" , "Cloths", 500);
		p.printProductDetails();
		
		ElectronicProduct ep = new ElectronicProduct("Laptop ", "Electronic" , 25000, 2);
		ep.printElectronicProdDetails();

	}

}
