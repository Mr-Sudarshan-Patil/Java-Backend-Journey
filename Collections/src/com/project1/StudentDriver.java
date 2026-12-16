package com.project1;

import java.util.ArrayList;
import java.util.Scanner;
public class StudentDriver {
	Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Student> student = new ArrayList<>();
		StudentDriver d = new StudentDriver();
	
		int num;
		while(true) {
			System.out.println("=======[Student Management Interface]========");
			System.out.println("1) Add Student In List");
			System.out.println("2) Display Student List");
			System.out.println("3) Search Student By Id:");
			System.out.println("4) Update Student Details");
			System.out.println("5) Delete The Student Details");
			System.out.println("6) Sort Student By Marks");
			System.out.println("7) Count Total Size of Students");
			System.out.println("=============================================");
			System.out.println("Please Enter which operation do you want to perform it...");
			
			num = sc.nextInt();
			
			switch(num) {
				case 1:
					d.setterStudetList(student);
					break;
				case 2: 
					try {
						d.printDetails(student);						
					}catch(InvalidItemException e) {
						System.out.println(e);
					}
					break;
				case 3: 
					try {
						d.searchByID(student);						
					}catch(DataNotFoundException e) {
						System.out.println(e);
					}
					break;
//				case 4: 
//					try {
//						d.updateData(student);						
//					}catch(DataNotFoundException e) {
//						System.out.println(e);
//					}
//					break;
					
				case 5:
					try {
						d.deleteData(student);						
					}catch(DataNotFoundException e) {
						System.out.println(e);
					}
				case 6:
					 
				case 7:
					d.countSize(student);
					break;
			}
		}
		
			
	}
	
	private void deleteData(ArrayList<Student> student) throws DataNotFoundException{
		System.out.println("Plese, tell which id wants to remove it");
		int ch = sc.nextInt();
		for(Object obj : student) {
			Student stud = (Student) obj;
			
			if(stud.rollNo == ch) {
				student.remove(stud);
			}else {
				
				throw new DataNotFoundException("Id Not Exist for Delete");
			}
			
		}
		
	}

	// adding to the student list
	
	public void setterStudetList(ArrayList<Student> student) {
		System.out.println("====[Add the Student Details]======");
		System.out.println("Enter the Student Roll Number");
		
		int rollNo = sc.nextInt();
		System.out.println("Enter the Student Name");
		String name = sc.next();
		System.out.println("Enter the Total Marks: ");
		int marks = sc.nextInt();
		student.add(new Student(rollNo, name, marks));
	}
	
	public void printDetails(ArrayList<Student> student) throws InvalidItemException {
		if(student.size() == 0) {
			
			throw new InvalidItemException("Data Not Added");
		}
		
		for(Object obj: student) {
			Student stud = (Student) obj;
			stud.printStudentDetails();
		}
	}
	
	public void searchByID(ArrayList<Student> student) throws DataNotFoundException {
		System.out.println("Please Enter the ID: ");
		int id = sc.nextInt(); 
		boolean isCheck = false;
		
		for(Object obj: student) {
			Student stud = (Student) obj;
			if(stud.rollNo == id) {
				isCheck = true;
				System.out.println("Student Name: " + stud.nameStudent);
				System.out.println("Student Marks: " + stud.marks);
			}
			
			if(!isCheck) {
				throw new DataNotFoundException("Student Data Not Found");
			}
		}
	}
	
	
	
//	public void updateData(ArrayList<Student> student)
//	{
//		System.out.print("Please, Enter the Id those student need to change the data");
//		int target = sc.nextInt();
//		
//		
//		for(Object obj: student) {
//			Student stud = (Student) obj;
//			if(stud.rollNo ==  target) {
//				System.out.println("Please enter the updated rollNo");
//				int rollNo = sc.nextInt();
//				System.out.print("Please enter the updated student name");
//			
//				
//			}
//		}
//	}
//	
	
	public void sortTheData(ArrayList<Student> student) {
		for(Object obj : student) {
			Student stud = (Student) obj;
			return stud. 
		}
	}
	
	public void countSize(ArrayList<Student> student) {
		int count = student.size();
		System.out.println("Size of Students: " + count);
	}
}