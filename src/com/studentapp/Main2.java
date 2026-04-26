package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {

	private static List<Student> studentList;
	
	public static void main(String[] args) {
		System.out.println("********************* Student Management System *********************");
		System.out.println("****************************** Welcome ******************************");

		studentList = new ArrayList<Student>();
		
		Student s1 = new Student("Ashish Najre", 30, "S-08");
		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("DSA");
		s1.enrollCourse("#C");
		
		Student s2 = new Student("Shankar Test", 29, "S-12");
		s2.enrollCourse("DSA");
		
		
		Student s3 = new Student("Ajinkya Kanakdande", 32, "S-17");
		s3.enrollCourse("JAVA");
		s3.enrollCourse("DSA");
		
		Student s4 = new Student("Yash", 24, "S-21");
		s4.enrollCourse("JAVA");
		s4.enrollCourse("DSA");
		
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3); 
		studentList.add(s4); 
		
		Student result = findStudentById("S-08");
		System.out.println("Result : "+result);
//		result.printStudentInfo();
		
		sortByName();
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
