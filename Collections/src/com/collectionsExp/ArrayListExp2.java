package com.collectionsExp;

import java.util.ArrayList;

public class ArrayListExp2 {

    public static void main(String[] args) {

        // Create an ArrayList of Strings
        ArrayList<String> fruits = new ArrayList<String>();

        // Add a null value to the ArrayList
        fruits.add(null);
        fruits.add("stawberry");
//        // Add an element at the last index
//        fruits.addFirst("apple");
//
//        // Add an element at the first index
//        fruits.addLast("banana");

        // Add an element at the specified index (index 1)
        fruits.add(1, "Mango");

        // Remove the element at index 0
        fruits.remove(0);

        // Get the total number of elements in the ArrayList
        int size = fruits.size();
        System.out.println(size);

        // Get the element at index 2
//        System.out.println(fruits.get(2));

        // Get the first element of the ArrayList
//        String reuslt =fruits.getFirst();
//        System.out.println(reuslt);

        // Get the last element of the ArrayList
//        System.out.println(fruits.getLast());

        // Print all elements of the ArrayList
        System.out.println(fruits);
    }
}