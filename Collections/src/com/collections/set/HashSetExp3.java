package com.collections.set;

import java.util.HashSet;

public class HashSetExp3 {

    public static void main(String[] args) {

        String element = "Nandurabr";

        // Step 1: Calculate String hashCode
        int hash = element.hashCode();

        System.out.println("Original hash: " + hash);

        // Step 2: Before Java 8
        int oldIndex = hash & 15; //till java 7

        System.out.println("Before Java 8 index: " + oldIndex);

        // Step 3: Java 8 onwards
        int spreadHash = hash ^ (hash >>> 16);

        System.out.println("Spread hash: " + spreadHash);

        int newIndex = spreadHash & 15;

        System.out.println("Java 8 onwards index: " + newIndex);
        
        
        // Calculate the index
        HashSet<String> name = new HashSet<String>();
        name.add("Sudarshan"); // -502593131 // 14
        name.add("Sagar"); // 79644074 //5
        
        int a = -502593131;
        int b = 79644074;
        
        //befor java 8 calculate with this method
        
        int indexA = a & 15;
        int indexB = b & 15;
        System.out.println("IndexA: " + indexA); //prev 5
        System.out.println("IndexB: " + indexB); //prev 10 
        
     // Step 3: Java 8 onwards
        int spreadHash1 = a ^ (a >>> 16);
        int spreadHash2 = b ^ (b >>> 16);
        
        int indexAFirst =  spreadHash1 & 15;
        int indexBFirst =  spreadHash2 & 15;
        System.out.println("indexAFirst: " + indexAFirst); //14
        System.out.println("indexBFirst: " + indexBFirst); //5
        
    }
}
