package com.autowiring.annotation;

	import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

	public class AutoMain1 {

	    public static void main(String[] args) {

	        ApplicationContext ctx =
	            new ClassPathXmlApplicationContext("com/autowiring/annotation/autowiringannotation.xml");

	     Emp1 em = ctx.getBean("em", Emp1.class);
	      System.out.println(em);
	    }
	}

