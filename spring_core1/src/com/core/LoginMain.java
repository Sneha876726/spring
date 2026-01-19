package com.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LoginMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Load XML configuration
        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get Person object using bean id "per"
        LoginBean l = ctx.getBean("login", LoginBean.class);

        // Print full details (calls toString)
        System.out.println(l);

	}

}
