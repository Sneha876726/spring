package com.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ResourceInjectionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//start the container
		ApplicationContext ctx=new ClassPathXmlApplicationContext("applicationContext.xml");
		ResourceInjection r=ctx.getBean("rs",ResourceInjection.class);
		r.process();

	}

}