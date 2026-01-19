package com.constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
   public static void main(String[] args) {


	  ApplicationContext ctx=new ClassPathXmlApplicationContext("com/constructor/constructor.xml");
	  Person sd = ctx.getBean("person", Person.class);
	  System.out.println(sd);
}
}
