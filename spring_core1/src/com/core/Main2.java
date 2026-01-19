package com.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main2 {

    public static void main(String[] args) {

        // Load XML configuration
        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get Person object using bean id "per"
        Person person = ctx.getBean("per", Person.class);

        // Print full details (calls toString)
        System.out.println(person);
    }
}
