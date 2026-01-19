package com.reference;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainReference {

	public static void main(String[] args) {

		ApplicationContext ctx =
				new ClassPathXmlApplicationContext("com/reference/reference.xml");

			A a = ctx.getBean("aref", A.class);

			System.out.println(a);

	}

}
