
	package com.constructor;

	import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

	public class MainAddition{
	    public static void main(String[] args) {
	        ApplicationContext ctx =
	            new ClassPathXmlApplicationContext("constructor.xml");

	        Addition add = ctx.getBean("ad", Addition.class);
	        add.doSum();
	    }
	}


