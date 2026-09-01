package com.test;

public class Student {
	static String collegeName="pace";
	String studentname;
	int studentid;
	int studentmarks;

	public static void main(String[] args) {
		System.out.println("student details");
		
		Student s=new Student();
		s.studentname="chinna";
		s.studentid=1552;
		s.studentmarks=80;
		System.out.println(collegeName);
		System.out.println(s.studentid);
		System.out.println(s.studentname);
		System.out.println(s.studentmarks);
		System.out.println();
		
		
		s.studentname="hari";
		s.studentid=1550;
		s.studentmarks=75;
		System.out.println(collegeName);
		System.out.println(s.studentid);
		System.out.println(s.studentname);
		System.out.println(s.studentmarks);
		
	

	}

}
