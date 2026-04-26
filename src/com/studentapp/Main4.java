package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {

	private static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {
		System.out.println("********************* Student Management System *********************");
		studentList = new ArrayList<Student>();
		scanner = new Scanner(System.in);
		while (true) {
			System.out.println("****************************** Welcome ******************************");
			System.out.println("Select an option.....");
			System.out.println("1.Register a student");
			System.out.println("2.Find student with studentId");
			System.out.println("3.List All Student Information");
			System.out.println("4.List Student Information in Sorted Order");
			System.out.println("5.Exit");

			int option = scanner.nextInt();

			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exist();
				break;

			default:
				System.out.println("Invalid option selected....Select option between 1 to 5..");
				break;
			}
		}
	}

	private static void printAllStudentData() {
		if(studentList.size()>0) {
			for (Student student : studentList) {
				student.printStudentInfo();
			}
		}else {
			System.err.println("No data found... List is empty....");
		}
	}

	private static void exist() {
		System.out.println("Good Bye!!!!");
		System.exit(0);
	}

	private static void findStudentById(Scanner scanner) {
		System.out.println("Enter the student Id to fetch student data");
		String studentId = scanner.next();
		Student studentFound = null;
		try {
			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
					.findFirst().orElseThrow(() -> new RuntimeException("No data found"));
		} catch (RuntimeException e) {
			System.err.println("Student with Id " + studentId + " not found!!!");
		}
		try {
		studentFound.printStudentInfo();
		} catch(NullPointerException e) {
			System.out.println("Search with valid student Id...");
		}
	}

	private static void enrollStudent(Scanner scanner) {
		System.out.println("Enter the student name");
		String studentName = scanner.next();

		System.out.println("Enter the student age");
		int studentAge = scanner.nextInt();

		System.out.println("Enter the student Id");
		String studentId = scanner.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);

		while (true) {
			System.out.println("Enter the course to be enrolled!!....");
			String courseName = scanner.next();
			if (courseName.equalsIgnoreCase("done")) {
				break;
			}
			newStudent.enrollCourse(courseName);
		}
		newStudent.printStudentInfo();
	}

	public static Student findStudentById(String studentId) {
		Student studentFound = null;
		try {
			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
					.findFirst().orElseThrow(() -> new RuntimeException("No data found"));
		} catch (RuntimeException e) {
			System.err.println("Student with Id " + studentId + " not found!!!");
		}
		return studentFound;
	}

	public static void sortByName() {
		Comparator<Student> studentComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

		/*
		 * new Comparator<Student>() {
		 * 
		 * @Override public int compare(Student o1, Student o2) { // TODO Auto-generated
		 * method stub return o1.getName().compareTo(o2.getName()); } };
		 */
		Collections.sort(studentList, studentComparator);
		printAllStudentData();
	}

}
