package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("********************* Student Management System *********************");
		System.out.println("****************************** Welcome ******************************");

		Student s1 = new Student("Ashish Najre", 31, "S-08");
		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
//		System.out.println(s1);
		s1.printStudentInfo();
		
		Student s2 = new Student("Shankar", 24, "S-12");
		s2.enrollCourse("DSA");
//		System.out.println(s2);
		s2.printStudentInfo();
		
		Student s3 = new Student("Ajinkya", 29, "S-17");
		s3.enrollCourse("JAVA");
//		System.out.println(s3);
		s3.printStudentInfo();
		
	}
 
}
