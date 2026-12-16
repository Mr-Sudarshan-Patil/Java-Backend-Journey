package com.project1;

public class Student {
	int rollNo;
	String nameStudent;
	int marks;
	
	Student(int _rollNo, String name, int marks){
		this.rollNo = _rollNo;
		this.nameStudent = name;
		this.marks = marks;
	}
	
	public void printStudentDetails() {
		System.out.println("===================");
		
		System.out.println("Roll No: " + rollNo);
		System.out.println("Student Name: " + nameStudent);
		System.out.println("Marks: " + marks);
		
		System.out.println("===================");
	}

	public int size() {
		// TODO Auto-generated method stub
		return size();
	}
}
