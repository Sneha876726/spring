package com.dao;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainPerson{

	public static void main(String[] args) {

		ApplicationContext ctx=new ClassPathXmlApplicationContext("applicationContext.xml");
		
		JdbcPersonDao jd = ctx.getBean("pdao", JdbcPersonDao.class);
		
		Person p = new Person(3, "Sneha");

	    jd.create(p);   // insert
	    System.out.println(jd.retrieve(3)); 
	}

}