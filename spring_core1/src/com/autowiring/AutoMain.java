package com.autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutoMain {

    public static void main(String[] args) {

        ApplicationContext ctx =
            new ClassPathXmlApplicationContext("com/autowiring/autowiring.xml");

        Emp em = ctx.getBean("em", Emp.class);
        System.out.println(em);
    }
}
