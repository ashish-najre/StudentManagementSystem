package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>(); // Initialization of courses !!
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to " + course + " successfully!!");
			} else {
				System.err.println("Student already enrolled to the course " + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println("======================== Student Information ========================");
		System.out.println("Student Name :" + name);
		System.out.println("Student Age :" + age);
		System.out.println("Sudent Id :" + studentId);
		System.out.println("Enrolled course :" + courses);
		System.out.println("======================== ******************* ========================");
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	// Validation Methods
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age !! Student age needs to be between 19 and 35");
			return false;
		}
	}

	public boolean validateName(String name) {
		// ashish, Ashish ASHISH
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher matcher = namePattern.matcher(name);

		if (matcher.matches()) {
			return true;
		} else {
			System.err
					.println("Invalid Student Name:" + name + " Name should contains only alphabets like Ashish Najre");
			return false;
		}
	}

	public boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-\\d+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid student Id: " + studentId + ". Student Id should be start with S-");
			return false;
		}
	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {
			return true;
		} else {
			System.err.println("Invalid course name!!! Please select courses from the list!! [Java, DSA, DevOps]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}
	
}