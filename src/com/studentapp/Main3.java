package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main3 {

	private static List<Student> studentList;
	
	public static void main(String[] args) {
		System.out.println("********************* Student Management System *********************");
		System.out.println("****************************** Welcome ******************************");

		studentList = new ArrayList<Student>();
		//Read input from the terminal
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter student name...");
		String name = scanner.next();
		System.out.println("You have entered student name "+name);
		System.out.println("Enter student age...");
		int age = scanner.nextInt();
		System.out.println("Student age is "+age);
	}
	
	public static Student findStudentById(String studentId) {
		Student result = null;
		try {
			result = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(()-> new RuntimeException("No data found"));
		} catch (RuntimeException e) {
			System.err.println("Student with Id " +studentId +" not found!!!");
		}
		return result;
	}
	
	public static void sortByName() {
		Comparator<Student> studentComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
				
				/*new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		};
		*/
		Collections.sort(studentList,studentComparator);
		System.out.println(studentList);
	}
 
}
