package com.remove.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class DemoMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext ctx = new AnnotationConfigApplicationContext(JavaConfig.class);
		
		Student student=ctx.getBean("getStudent",Student.class);
		System.out.println(student);
		
		

	}

}
