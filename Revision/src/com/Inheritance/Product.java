package com.Inheritance;

public class Product {
	public String productName;
	public String type;
	public int price;
	
	Product(String productName, String type, int price){
		this.productName = productName;
		this.type = type;
		this.price = price;
	}
	
	public void printProductDetails() {
		System.out.println("Product Name: " + productName);
		System.out.println("Product Type: " + type);
		System.out.println("Product Price: " + price);
	}
	
}
