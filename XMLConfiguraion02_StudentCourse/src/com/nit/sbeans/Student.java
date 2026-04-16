package com.nit.sbeans;

public class Student {
	private int studentId;
	private String studentName;
	private Course course;
	public Student(int studentId, String studentName, Course course) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.course = course;
	}
	public String displayStudentInfo() {
	return "Student ID: "+studentId+
				"\n Student Name: "+studentName+
				"\nCourse:--\n"+course;
	}
}
