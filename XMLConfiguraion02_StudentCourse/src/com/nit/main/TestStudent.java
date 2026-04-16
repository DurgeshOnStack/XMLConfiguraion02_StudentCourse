package com.nit.main;
	import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbeans.Student;

	public class TestStudent {
	public static void main(String[]args) {
		FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("C:\\Users\\DURGESH TIWARI\\eclipse-workspace\\Spring_App\\StudentCourse\\src\\com\\nit\\config\\applicationContext.xml");
		Student s1=(Student) ctx.getBean("s");
		System.out.println(s1.displayStudentInfo());
	}
	}


