package com.nit.sbeans;

public class Course {
private int courseId;
private String courseName;
public Course(int courseId, String courseName) {
	super();
	this.courseId = courseId;
	this.courseName = courseName;
}
public String toString(){
	return "Course Id: "+courseId+
			"\n Course Name: "+courseName;
}
}
