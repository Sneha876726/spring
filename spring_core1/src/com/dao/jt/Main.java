package com.dao.jt;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.dao.JdbcPersonDao;
import com.dao.Person;
import com.remove.xml.JavaConfig;
import com.remove.xml.Student;

public class Main {

	public static void main(String[] args) {

		ApplicationContext ctx=new ClassPathXmlApplicationContext("applicationContext.xml");
		
jdbcPersonDao jd=ctx.getBean("tem",jdbcPersonDao.class);		
		Person p = new Person(55, "Rupali");

	    jd.create(p);   // insert
	    System.out.println(jd.retrieve(10)); 
	    
	    System.out.println(jd.list());
	}

}